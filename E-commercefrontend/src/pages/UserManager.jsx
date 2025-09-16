import React, { useEffect, useState } from "react";
import "./UserManager.css";
import axios from "axios";
import User from "../components/User";

function UserManager() {
  const [users, setUsers] = useState([]);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  const fetchUsers = async () => {
    try {
      const token = localStorage.getItem("token");
      const res = await axios.get("http://localhost:8080/api/user/all", {
        headers: {
          Authorization: `Bearer ${token}`,
          "Content-Type": "application/json",
        },
      });
      setUsers(res.data);
    } catch (err) {
      console.log(err);
      setError(err.response?.data || "Failed to fetch users");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchUsers();
  }, []);

  return (
    <div className="usermanager-container">
      <h2 className="usermanager-title">User Management</h2>

      {loading && <p className="status-msg">Loading users...</p>}
      {error && <p className="error-msg">{error}</p>}

      <div className="usermanager-list">
        {users.length > 0 ? (
          users.map((user) => (
            <User
              key={user.id}
              user={user}
              refreshUsers={fetchUsers}
            />
          ))
        ) : (
          !loading && <p className="status-msg">No users found.</p>
        )}
      </div>
    </div>
  );
}

export default UserManager;
