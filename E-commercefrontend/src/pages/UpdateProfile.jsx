import React, { useEffect, useState } from "react";
import "./UpdateProfile.css";
import axios from "axios";

function UpdateProfile() {
  const [user, setUser] = useState({});
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [username, setUsername] = useState("");
  const [email, setEmail] = useState("");
  const [profilePic, setProfilePic] = useState("");

  useEffect(() => {
    const fetchUser = async () => {
      try {
        const token = localStorage.getItem("token");
        const res = await axios.get("http://localhost:8080/api/user/me", {
          headers: { Authorization: `Bearer ${token}` },
        });

        setUser(res.data);
        setEmail(res.data.email || "");
        setUsername(res.data.username || "");
        setProfilePic(res.data.profilePicUrl || "");
      } catch (err) {
        console.error("Error fetching user:", err);
        setError("Failed to load user profile.");
      } finally {
        setLoading(false);
      }
    };

    fetchUser();
  }, []);

  const handleUpdateProfile = async (e) => {
    e.preventDefault();
    try {
        user.username = username;
        user.email = email;
        user.profilePicUrl = profilePic;
      const token = localStorage.getItem("token");
      await axios.post(
      "http://localhost:8080/api/user/update",
   {
    username,
    email,
    profilePicUrl: profilePic,
  },
  {
    headers: { Authorization: `Bearer ${token}` },
  }
);
      alert("Profile updated successfully!");
    } catch (err) {
      console.error("Error updating profile:", err);
      setError("Failed to update profile.");
    }
  };

  if (loading) return <p className="profile-loading">Loading profile...</p>;
  if (error) return <p className="profile-error">{error}</p>;

  return (
    <div className="profile-container">
      <h2 className="profile-header">Update Your Profile</h2>
      <form className="profile-form" onSubmit={handleUpdateProfile}>
        <label>Username</label>
        <input
          type="text"
          name="username"
          value={username}
          onChange={(e) => setUsername(e.target.value)}
        />

        <label>Email</label>
        <input
          type="text"
          name="email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
        />

        <label>Profile Picture URL</label>
        <input
          type="text"
          name="profilePic"
          value={profilePic}
          onChange={(e) => setProfilePic(e.target.value)}
        />

        {profilePic && (
          <div className="profile-pic-preview">
            <img src={profilePic} alt="Profile Preview" />
          </div>
        )}

        <button type="submit" className="profile-update-btn">
          Update Profile
        </button>
      </form>
    </div>
  );
}

export default UpdateProfile;
