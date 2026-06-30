import { useState } from "react";
import api from "../services/api";
import { useNavigate, Link } from "react-router-dom";

function Login() {
    const navigate = useNavigate();

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");

    const handleLogin = async () => {
        setError("");
        try {
            const response = await api.post("/login", { email, password });
            const token = response.data;
            localStorage.setItem("token", token);
            console.log("Token saved!");
            navigate("/movies");
        } catch (error) {
            setError("Invalid email or password. Please try again.");
            console.log(error);
        }
    };

    return (
        <div>
            <h1>Login</h1>

            <input
                type="email"
                placeholder="Email"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
            />

            <br /><br />

            <input
                type="password"
                placeholder="Password"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
            />

            <br /><br />

            {error && <p style={{ color: "red" }}>{error}</p>}

            <button onClick={handleLogin}>
                Login
            </button>

            <p>New here? <Link to="/register">Create an account</Link></p>
        </div>
    );
}

export default Login;