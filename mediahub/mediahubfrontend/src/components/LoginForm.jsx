import { useState } from 'react';
import authService from '../services/authService';
import '../styles/LoginForm.css';

export default function LoginForm() {
    const [formData, setFormData] = useState({ username: '', password: '' });
    const [message, setMessage] = useState('');

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData(prev => ({ ...prev, [name]: value }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const data = await authService.login(formData.username, formData.password);
            setMessage('Login erfolgreich!');
            console.log('Token:', data.token);
        } catch (error) {
            setMessage(`Fehler: ${error.message}`);
        }
    };

    return (
        <form onSubmit={handleSubmit} className="login-form">
            <input
                type="text"
                name="username"
                placeholder="Benutzername"
                value={formData.username}
                onChange={handleChange}
                required
            />
            <input
                type="password"
                name="password"
                placeholder="Passwort"
                value={formData.password}
                onChange={handleChange}
                required
            />
            <button type="submit">Anmelden</button>
            {message && <p>{message}</p>}
        </form>
    );
}
