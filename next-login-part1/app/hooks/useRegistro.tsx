'use client';

import { useState } from 'react';
import { useRouter } from 'next/navigation';
import api from '../lib/api';
import Cookies from 'js-cookie';

export function useRegistro() {
    const router = useRouter();

    // Estados simples e separados, iguais aos do cadastro de produtos
    const [name, setName] = useState('');
    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');

    // Função disparada ao clicar no botão Entrar
    function registrar(evento: React.FormEvent) {
        evento.preventDefault(); // Evita que a página recarregue

        // Montamos o objeto que vai para a API
        const dadosRegistro = {
            username: username,
            password: password,
            name: name
        };

        api.post('/users/', dadosRegistro)
            .then((resposta) => {
                alert("usuario cadastrado com sucesso");
                
                router.push('/');
            })
            .catch(() => {
                // Mostra o erro simples se a senha estiver errada
                alert('cadastro falhou');
            });
    }

    // Exportamos tudo que a tela vai precisar
    return {
        username, setUsername,
        password, setPassword,
        name, setName,
        registrar
    };
}