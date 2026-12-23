Thuto Bank

A practice banking app for learning how to move money safely. A customer can see their accounts and send money to another account. Payments that arrive at the same moment can't lose or create money.

Built with Jakarta EE 11 on WildFly 42, PostgreSQL 16 and React.

All people, account numbers and money in this project are made up. There is no login yet, so run it only on your own computer.

What it demonstrates
Transactions. Each transfer runs in one database transaction. If anything fails halfway, the whole transfer is rolled back.
Lost updates, and how to stop them. Without a lock, 40 payments of R1 sent at the same moment were all accepted, but only R3 left the account. Locking the account rows with SELECT ... FOR UPDATE fixed it: R40 left, R40 arrived.
Deadlock prevention. Accounts are always locked lowest id first, so two people paying each other can't block each other forever.
Exact money. NUMERIC(19, 2) in PostgreSQL and BigDecimal in Java, never double.
Rules in two places. Java refuses bad payments with a clear message. A CHECK constraint in the database stops a negative balance even if the Java has a bug.
Project structure
text
thuto-bank/
  docker-compose.yml     PostgreSQL in Docker, on port 5433
  schema.sql             Tables and sample accounts
  hammer.mjs             Sends 40 payments at once to test concurrency
  backend/               Jakarta EE REST API, built as a WAR
    src/main/java/za/thutobank/
      RestConfig.java          Switches on REST under /api
      Account.java             JPA entity for the account table
      AccountResource.java     GET /api/accounts
      TransferResource.java    POST /api/transfers, checks the input
      TransferService.java     Moves the money inside a transaction
      TransferRequest.java     The JSON a transfer sends
      BankException.java       A refusal that rolls the transaction back
      BankExceptionMapper.java Turns a refusal into a JSON error
    src/main/resources/META-INF/persistence.xml
    src/main/webapp/WEB-INF/web.xml
  frontend/              React app, built with Vite
API
Method	URL	What it does
GET	/api/accounts	Lists the customer's accounts and balances
POST	/api/transfers	Sends money; returns 204 on success

A transfer request looks like this:

json
{ "fromAccountId": 1, "toAccountNumber": "1000000003", "amount": "250.00" }

A refusal returns a status code and a message, for example 422 with { "message": "Not enough money in Main account." }.

Running it

You need JDK 21, Maven (or IntelliJ, which includes it), Node 22, Docker Desktop and WildFly 42.0.1.Final. Download the zip without -src in its name.

Start the database from the thuto-bank folder:
powershell
docker compose up -d
Start WildFly from its own folder, in a separate terminal, and leave it running:
powershell
.\bin\standalone.bat
Build and deploy the backend. From backend, run mvn package. Then copy backend\target\thuto-bank.war into WildFly's standalone\deployments folder. WildFly deploys it by itself.
Check the backend at http://localhost:8080/thuto-bank/api/accounts. You should see two accounts.
Start React from frontend, in another terminal:
powershell
npm install
npm run dev

Then open http://localhost:5173.

To start again with fresh data, run docker compose down, then docker compose up -d.

Testing that the books balance

Send 40 payments at once:

powershell
node hammer.mjs

It should print OK. Then check that the bank's total hasn't changed from R7500.00:

powershell
