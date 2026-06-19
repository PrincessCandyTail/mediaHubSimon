const API_BASE_URL = 'http://localhost:8080/auth';

const authService = {
    register: async (firstName, lastName, email, password) => {
        const response = await fetch(`${API_BASE_URL}/register`, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({
                firstName,
                lastName,
                email,
                password
            })
        });
        return response.status;
    },

    confirmRegistration: async (token) => {
        const response = await fetch(`${API_BASE_URL}/register/confirm/${token}`, {
            method: 'GET'
        });
        return response.status;
    },

    login: async (username, password) => {
        const response = await fetch(`${API_BASE_URL}/login`, {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify({username, password})
        });
        if (response.ok) {
            const data = await response.json();
            localStorage.setItem('token', data.token);
            return data;
        }
        throw new Error('Login fehlgeschlagen');
    },

    logout: () => {
        localStorage.removeItem('token');
    },

    getToken: () => localStorage.getItem('token')
};

export default authService;