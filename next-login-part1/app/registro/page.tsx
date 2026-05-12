'use client';

import Link from 'next/link';
import { useRegistro } from '../hooks/useRegistro';
import '../formStyle.css'

export default function registrar() {
    // Puxamos as funções e variáveis do nosso Hook
    const {
        username, setUsername,
        password, setPassword,
        name, setName,
        registrar
    } = useRegistro();

    return (
        <div className="login-container">
            <div className="login-card">
                <h1>Realize seu cadastro</h1>

                {/* Quando o formulário for submetido, chama a função entrar */}
                <form onSubmit={registrar}>

                    <div className="input-group">
                        <input
                            type="text"
                            placeholder="Digite seu nome"
                            value={name}
                            onChange={(e) => setName(e.target.value)} // Atualiza apenas o username
                            className="input-field"
                            required
                        />
                    </div>

                    <div className="input-group">
                        <input
                            type="text"
                            placeholder="Digite seu Usuário"
                            value={username}
                            onChange={(e) => setUsername(e.target.value)} // Atualiza apenas o username
                            className="input-field"
                            required
                        />
                    </div>

                    <div className="input-group">
                        <input
                            type="password"
                            placeholder="Digite sua Senha"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)} // Atualiza apenas o password
                            className="input-field"
                            required
                        />
                    </div>

                    <button type="submit" className="btn-login">
                        Cadastrar no sistema
                    </button>
                </form>
            </div>
        </div>
    );
}