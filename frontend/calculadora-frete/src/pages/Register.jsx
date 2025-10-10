import React, {useState} from "react";
import { useNavigate, Link } from "react-router-dom";
import api from "../api/api.js";
import InputField from "../components/InputField.jsx";

export default function Register() {
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const navigate = useNavigate();

    async function handleRegister(e) {
        e.preventDefault();
        try {
            await api.post("/auth/register", { username, password });
            alert("Cadastro realizado com sucesso!");
            navigate("/");
        } catch (err) {
            alert("Erro ao cadastrar!");
        }
    }

    return (
        <div className="min-h-screen flex items-center justify-center bg-gray-100">
            <form
                onSubmit={handleRegister}
                className="bg-white p-8 rounded-2xl shadow-md w-80"
            >
                <h2 className="text-2xl font-bold text-center mb-6">Cadastro</h2>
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
                    className="w-full bg-green-600 text-white py-2 rounded-lg hover:bg-green-700 transition"
                >
                    Cadastrar
                </button>
                <p className="text-sm text-center mt-4">
                    Já tem uma conta?{" "}
                    <Link to="/" className="text-green-600 hover:underline">
                        Fazer login
                    </Link>
                </p>
            </form>
        </div>
    );


}