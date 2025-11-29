import React, { useEffect, useState } from "react";
import api from "../../utils/api";
import "./Dashboard.css";

export default function ProcessPayments() {
  const [expenses, setExpenses] = useState([]);
  const [processingIds, setProcessingIds] = useState(new Set());
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    fetchExpenses();
  }, []);

  const fetchExpenses = async () => {
    setLoading(true);
    try {
      const { data } = await api.get("/expenses?status=APPROVED");
      // Only unpaid
      setExpenses(Array.isArray(data) ? data.filter((e) => !e.paid) : []);
    } catch (e) {
      console.error("fetchExpenses error:", e?.response?.data || e.message);
      // you can show a toast or alert here if desired
    } finally {
      setLoading(false);
    }
  };

  // helper to manage processingIds (since Set is not reactive by reference)
  const addProcessing = (id) => {
    setProcessingIds((prev) => {
      const s = new Set(prev);
      s.add(id);
      return s;
    });
  };
  const removeProcessing = (id) => {
    setProcessingIds((prev) => {
      const s = new Set(prev);
      s.delete(id);
      return s;
    });
  };

  const handlePay = async (expenseId) => {
    addProcessing(expenseId);

    try {
      // call your new backend endpoint that creates a Payment and marks expense paid
      const { data: payment } = await api.post(`/payments/process/${expenseId}`);

      // remove the paid expense from UI
      setExpenses((prev) => prev.filter((e) => e.id !== expenseId));

      // show helpful success message
      const tx = payment?.transactionId || payment?.id || "unknown";
      alert(`Payment successful!\nTransaction: ${tx}`);
    } catch (e) {
      // Try to extract a useful message from axios error shape
      const status = e?.response?.status;
      const serverMsg =
        e?.response?.data?.message ||
        e?.response?.data ||
        e?.message ||
        "Unknown error";

      console.error("Payment error:", status, e?.response?.data || e.message);
      alert(`Payment failed: ${serverMsg}`);
    } finally {
      removeProcessing(expenseId);
    }
  };

  return (
    <div className="dashboard-container">
      <div className="card">
        <h2>Process Payments</h2>

        {loading ? (
          <p>Loading...</p>
        ) : expenses.length ? (
          <table className="table">
            <thead>
              <tr>
                <th>Employee</th>
                <th>Amount</th>
                <th>Description</th>
                <th>Status</th>
              </tr>
            </thead>
            <tbody>
              {expenses.map((e) => {
                const processing = processingIds.has(e.id);
                return (
                  <tr key={e.id}>
                    <td>{e.employeeName}</td>
                    <td>{e.amount}</td>
                    <td>{e.description}</td>
                    <td>
                      <button
                        className="btn"
                        onClick={() => handlePay(e.id)}
                        disabled={processing}
                      >
                        {processing ? "Processing..." : "Pay Now"}
                      </button>
                    </td>
                  </tr>
                );
              })}
            </tbody>
          </table>
        ) : (
          <p>All approved payments are processed!</p>
        )}
      </div>
    </div>
  );
}
