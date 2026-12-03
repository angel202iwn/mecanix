const API_BASE_URL = "/api/auth";

document.addEventListener("DOMContentLoaded", () => {
    const tabLogin = document.getElementById("tabLogin");
    const tabRegistro = document.getElementById("tabRegistro");
    const loginForm = document.getElementById("loginForm");
    const registroForm = document.getElementById("registroForm");

    const emailInput = document.getElementById("email");
    const passwordInput = document.getElementById("password");
    const togglePasswordBtn = document.getElementById("togglePassword");
    const alertBox = document.getElementById("alertBox");
    const alertMessage = document.getElementById("alertMessage");
    const submitBtn = document.getElementById("submitBtn");
    const btnText = document.getElementById("btnText");
    const btnSpinner = document.getElementById("btnSpinner");

    function mostrarAlerta(msg, esExito = false) {
        alertMessage.textContent = msg;
        alertBox.classList.remove("hidden");
        if (esExito) {
            alertBox.style.background = "rgba(16, 185, 129, 0.14)";
            alertBox.style.borderColor = "rgba(16, 185, 129, 0.45)";
            alertBox.style.color = "#6ee7b7";
        } else {
            alertBox.style.background = "";
            alertBox.style.borderColor = "";
            alertBox.style.color = "";
        }
    }

    function ocultarAlerta() {
        alertBox.classList.add("hidden");
    }

    tabLogin.addEventListener("click", () => {
        tabLogin.classList.add("active");
        tabRegistro.classList.remove("active");
        loginForm.classList.remove("hidden");
        registroForm.classList.add("hidden");
        ocultarAlerta();
    });

    tabRegistro.addEventListener("click", () => {
        tabRegistro.classList.add("active");
        tabLogin.classList.remove("active");
        registroForm.classList.remove("hidden");
        loginForm.classList.add("hidden");
        ocultarAlerta();
    });

    togglePasswordBtn.addEventListener("click", () => {
        const isPassword = passwordInput.type === "password";
        passwordInput.type = isPassword ? "text" : "password";
        togglePasswordBtn.textContent = isPassword ? "🙈" : "👁️";
    });

    loginForm.addEventListener("submit", async (e) => {
        e.preventDefault();
        ocultarAlerta();
        document.getElementById("emailError").textContent = "";
        document.getElementById("passwordError").textContent = "";

        const email = emailInput.value.trim();
        const password = passwordInput.value;

        let valid = true;
        if (!email || !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
            document.getElementById("emailError").textContent = "Ingresa un correo válido.";
            valid = false;
        }
        if (!password || password.length < 6) {
            document.getElementById("passwordError").textContent = "Mínimo 6 caracteres.";
            valid = false;
        }
        if (!valid) return;

        submitBtn.disabled = true;
        btnText.textContent = "Verificando...";
        btnSpinner.classList.remove("hidden");

        try {
            const response = await fetch(`${API_BASE_URL}/login`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ email, password })
            });

            const data = await response.json();
            if (!response.ok) {
                throw new Error(data.mensaje || "Correo o contraseña incorrectos.");
            }

            localStorage.removeItem("mecanix_token");
            localStorage.removeItem("mecanix_user");
            sessionStorage.removeItem("mecanix_token");
            sessionStorage.removeItem("mecanix_user");

            const storage = document.getElementById("rememberMe").checked ? localStorage : sessionStorage;
            storage.setItem("mecanix_token", data.token);
            storage.setItem("mecanix_user", JSON.stringify(data.user));

            window.location.href = "dashboard.html";
        } catch (error) {
            mostrarAlerta(error.message, false);
        } finally {
            submitBtn.disabled = false;
            btnText.textContent = "Iniciar Sesión";
            btnSpinner.classList.add("hidden");
        }
    });

    registroForm.addEventListener("submit", async (e) => {
        e.preventDefault();
        ocultarAlerta();

        const nombre = document.getElementById("regNombre").value.trim();
        const email = document.getElementById("regEmail").value.trim();
        const rol = document.getElementById("regRol").value;
        const password = document.getElementById("regPassword").value;

        if (!nombre || !email || password.length < 6) {
            mostrarAlerta("Completa nombre, correo válido y contraseña (mínimo 6 caracteres).", false);
            return;
        }

        const regBtn = document.getElementById("regSubmitBtn");
        const regText = document.getElementById("regBtnText");
        regBtn.disabled = true;
        regText.textContent = "Enviando...";

        try {
            const response = await fetch(`${API_BASE_URL}/registro`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ nombre, email, rol, password })
            });

            const data = await response.json();
            if (!response.ok) {
                throw new Error(data.mensaje || "No se pudo enviar la solicitud.");
            }

            registroForm.reset();
            mostrarAlerta(data.mensaje, true);
        } catch (error) {
            mostrarAlerta(error.message, false);
        } finally {
            regBtn.disabled = false;
            regText.textContent = "Enviar Solicitud";
        }
    });
});