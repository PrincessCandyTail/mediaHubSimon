import { useState } from 'react';
import RegisterForm from './components/RegisterForm';
import LoginForm from './components/LoginForm';

export default function App() {
    const [isLogin, setIsLogin] = useState(true);

    return (
        <div className="container">
            <header>
                <h1>Media Hub</h1>
                <p></p>
            </header>
            {isLogin ? <LoginForm /> : <RegisterForm />}
            <button onClick={() => setIsLogin(!isLogin)} className="toggle-btn">
                {isLogin ? 'Zur Registrierung' : 'Zum Login'}
            </button>
        </div>
    );
}
