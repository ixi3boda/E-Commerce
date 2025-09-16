import React, { useEffect, useState} from "react";
import "./Profile.css";
import { jwtDecode } from "jwt-decode";
import axios from "axios";
import { useNavigate } from "react-router-dom";

function Profile() {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  const token = localStorage.getItem("token");

  useEffect(() => {
    if (!token) return;

    const fetchUser = async () => {
      try {
        const response = await axios.get("http://localhost:8080/api/user/me", {
          headers: { Authorization: `Bearer ${token}` },
        });
        setUser(response.data);
      } catch (err) {
        console.error("Failed to fetch user:", err);
      } finally {
        setLoading(false);
      }
    };

    fetchUser();
  }, [token]);

  const handleUpdateProfile = () => {
    navigate("/profile/update");
  };

  if (loading) return <p>Loading profile...</p>;

  return (
    <div className="profile-card">
      <img
        src={user?.profilePicUrl}
        alt="Profile"
        className="profile-image"
      />
      <h2>{user?.username}</h2>
      <p>Email: {user?.email}</p>
      <p>Role: {user?.role?.name || "USER"}</p>

      <button className="profile-btn" onClick={handleUpdateProfile}>
        Update Profile
      </button>
    </div>
  );
}

export default Profile;
