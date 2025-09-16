import React, { useState } from "react";
import "./User.css";
import axios from "axios";

const User = ({ user, refreshUsers }) => {
  const [error, setError] = useState("");

  const handlePromote = async () => {
    try {
      const token = localStorage.getItem("token");
      await axios.post(
        `http://localhost:8080/api/user/promote/${user.email}`,
        null,
        {
          headers: {
            Authorization: `Bearer ${token}`,
            "Content-Type": "application/json",
          },
        }
      );
      refreshUsers(); 
    } catch (err) {
      console.log(err);
      setError(err);
    }
  };

  const handleDemote = async () => {
    try {
      const token = localStorage.getItem("token");
      await axios.post(
        `http://localhost:8080/api/user/demote/${user.email}`,
        null,
        {
          headers: {
            Authorization: `Bearer ${token}`,
            "Content-Type": "application/json",
          },
        }
      );
      refreshUsers();
    } catch (err) {
      console.log(err);
      setError(err);
    }
  };

  return (
    <div className="user-card">
      <img
        src={
          user.profilePicUrl ||
          "https://cdn-icons-png.flaticon.com/512/149/149071.png"
        }
        alt="profile"
        className="user-avatar"
      />
      <div className="user-info">
        <h3 className="user-username">{user.username}</h3>
        <p className="user-email">{user.email}</p>
        <p className="user-role">
          <strong>Role:</strong> {user.role}
        </p>
      </div>
      <div className="user-actions">
        <button className="btn promote" onClick={handlePromote}>
          Promote
        </button>
        <button className="btn demote" onClick={handleDemote}>
          Demote
        </button>
      </div>
    </div>
  );
};

export default User;
