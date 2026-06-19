import { useState } from 'react';
import authService from '../services/authService';
import '../styles/RegisterForm.css';

export default function RegisterForm() {
  const [formData, setFormData] = useState({
    firstName: '',
    lastName: '',
    email: '',
    password: ''
  });
  const [message, setMessage] = useState('');

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData(prev => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const status = await authService.register(
          formData.firstName,
          formData.lastName,
          formData.email,
          formData.password
      );
      setMessage(`Registrierung erfolgreich (Status: ${status}). Bitte E-Mail bestätigen.`);
    } catch (error) {
      setMessage(`Fehler: ${error.message}`);
    }
  };

  return (
      <form onSubmit={handleSubmit} className="register-form">
        <input
            type="text"
            name="firstName"
            placeholder="Vorname"
            value={formData.firstName}
            onChange={handleChange}
            required
        />
        <input
            type="text"
            name="lastName"
            placeholder="Nachname"
            value={formData.lastName}
            onChange={handleChange}
            required
        />
        <input
            type="email"
            name="email"
            placeholder="E-Mail"
            value={formData.email}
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
        <button type="submit">Registrieren</button>
        {message && <p>{message}</p>}
      </form>
  );
}
