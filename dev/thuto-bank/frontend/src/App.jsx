import { useEffect, useState } from 'react';
import './App.css';

function rands(amount) {
  return 'R' + Number(amount).toLocaleString('en-ZA', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
}

export default function App() {
  const [accounts, setAccounts] = useState([]);

  function loadAccounts() {
    fetch('/api/accounts')
        .then((response) => response.json())
        .then(setAccounts);
  }

  useEffect(loadAccounts, []);

  return (
      <main className="page">
        <h1>Thuto Bank</h1>

        <div className="accounts">
          {accounts.map((account) => (
              <div className="account" key={account.id}>
                <span>{account.name}</span>
                <strong>{rands(account.balance)}</strong>
                <small>{account.accountNumber}</small>
              </div>
          ))}
        </div>
          {accounts.length > 0 && <TransferForm accounts={accounts} onSent={loadAccounts} />}
      </main>
  );
}

function TransferForm({ accounts, onSent }) {
    const [fromId, setFromId] = useState(accounts[0].id);
    const [toNumber, setToNumber] = useState('');
    const [amount, setAmount] = useState('');
    const [message, setMessage] = useState('');

    async function send(event) {
        event.preventDefault();
        setMessage('Sending…');

        const response = await fetch('/api/transfers', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ fromAccountId: Number(fromId), toAccountNumber: toNumber, amount }),
        });

        if (response.ok) {
            setMessage(rands(amount) + ' sent.');
            setAmount('');
            onSent();
        } else {
            const error = await response.json().catch(() => null);
            setMessage(error?.message ?? 'Something went wrong. Please try again.');
        }
    }

    return (
        <form className="transfer" onSubmit={send}>
            <h2>Send money</h2>

            <label>
                From
                <select value={fromId} onChange={(e) => setFromId(e.target.value)}>
                    {accounts.map((account) => (
                        <option key={account.id} value={account.id}>{account.name}</option>
                    ))}
                </select>
            </label>

            <label>
                To account number
                <input value={toNumber} onChange={(e) => setToNumber(e.target.value)} placeholder="1000000003" required />
            </label>

            <label>
                Amount in rands
                <input value={amount} onChange={(e) => setAmount(e.target.value)} placeholder="250.00" required />
            </label>

            <button type="submit">Send money</button>
            <p role="status">{message}</p>
        </form>
    );
}