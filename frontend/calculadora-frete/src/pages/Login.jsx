import React, {useState} from "react";
import {useNavigate, Link} from "react-router-dom";
import api from "../api/api.js";
import InputField from "../components/InputField.jsx";

export default function Login(){
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const navigate = useNavigate();

    async function handleLogin(e) {
        e.preventDefault();
        try{
            const response = await api.post("http://localhost:8080/auth/login", {username, password});
            localStorage.setItem("token", response.data.token);
            navigate("/home");
        }catch(err){
            alert("Usuario ou senha invalidos");
        }
    }

    return (
        <div className="min-h-screen flex items-center justify-center bg-gray-100">
            <form
                onSubmit={handleLogin}
                className="bg-white p-8 rounded-2xl shadow-md w-80"
            >
            <h2 className="text-2xl font-bold text-center mb-6">Login</h2>
                <InputField
                label="Usuário"
                value={username}
                onChange={(e) => setUsername(e.target.value)}
                />
                <InputField
                    label="Senha"
                    type="password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                />
            <button
                type="submit"
                className="w-full bg-blue-600 text-white py-2 rounded-lg hover:bg-blue-700 transition"
            >
            Entrar
            </button>
            <p className="text-sm text-center mt-4">
                Não tem uma conta?{" "}
                <Link to="/register" className="text-blue-600 hover:underline">
                    Cadastre-se
                </Link>
            </p>
            </form>
        </div>
    );
}