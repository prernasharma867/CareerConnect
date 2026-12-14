<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Login | CareerConnect</title>
    <style>
        :root {
            --primary: #1e3a8a;
            --primary-dark: #172554;
            --bg-start: #eef2ff;
            --bg-end: #e2e8f0;
            --card-bg: #ffffff;
            --text-main: #0f172a;
            --text-muted: #64748b;
            --border-color: #cbd5e1;
            --error-bg: #fef2f2;
            --error-border: #fecaca;
            --error-text: #b91c1c;
            --success-bg: #f0fdf4;
            --success-border: #bbf7d0;
            --success-text: #15803d;
            --info-bg: #eff6ff;
            --info-border: #bfdbfe;
            --info-text: #1d4ed8;
            --warn-bg: #fffbeb;
            --warn-border: #fde68a;
            --warn-text: #b45309;
        }

        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
        }

        body {
            font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, var(--bg-start), var(--bg-end));
            color: var(--text-main);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
        }

        .login-container {
            width: 100%;
            max-width: 420px;
            background-color: var(--card-bg);
            border-radius: 14px;
            box-shadow: 0 12px 28px rgba(15, 23, 42, 0.1);
            overflow: hidden;
        }

        .login-header {
            background-color: var(--primary);
            color: #ffffff;
            padding: 24px 20px;
            text-align: center;
        }

        .login-header h1 {
            font-size: 1.5rem;
            margin-bottom: 6px;
        }

        .login-header p {
            font-size: 0.9rem;
            opacity: 0.9;
        }

        .login-body {
            padding: 28px 24px;
        }

        .alert {
            padding: 12px 14px;
            border-radius: 8px;
            font-size: 0.88rem;
            margin-bottom: 16px;
            border: 1px solid transparent;
            line-height: 1.4;
        }

        .alert-error {
            background-color: var(--error-bg);
            border-color: var(--error-border);
            color: var(--error-text);
        }

        .alert-success {
            background-color: var(--success-bg);
            border-color: var(--success-border);
            color: var(--success-text);
        }

        .alert-info {
            background-color: var(--info-bg);
            border-color: var(--info-border);
            color: var(--info-text);
        }

        .alert-warning {
            background-color: var(--warn-bg);
            border-color: var(--warn-border);
            color: var(--warn-text);
        }

        .form-group {
            margin-bottom: 18px;
        }

        .form-group label {
            display: block;
            font-size: 0.9rem;
            font-weight: 600;
            margin-bottom: 6px;
            color: var(--text-main);
        }

        .input-wrapper {
            position: relative;
            display: flex;
            align-items: center;
        }

        .form-control {
            width: 100%;
            padding: 11px 12px;
            font-size: 0.95rem;
            border: 1px solid var(--border-color);
            border-radius: 8px;
            outline: none;
            transition: border-color 0.2s ease, box-shadow 0.2s ease;
        }

        .form-control:focus {
            border-color: var(--primary);
            box-shadow: 0 0 0 3px rgba(30, 58, 138, 0.14);
        }

        .password-input {
            padding-right: 68px;
        }

        .toggle-btn {
            position: absolute;
            right: 8px;
            background: transparent;
            border: none;
            color: var(--primary);
            font-size: 0.82rem;
            font-weight: 600;
            cursor: pointer;
            padding: 4px 6px;
        }

        .toggle-btn:hover {
            text-decoration: underline;
        }

        .btn-submit {
            width: 100%;
            padding: 12px;
            background-color: var(--primary);
            color: #ffffff;
            border: none;
            border-radius: 8px;
            font-size: 1rem;
            font-weight: 600;
            cursor: pointer;
            transition: background-color 0.2s ease;
        }

        .btn-submit:hover {
            background-color: var(--primary-dark);
        }

        .divider {
            height: 1px;
            background-color: #e2e8f0;
            margin: 22px 0;
        }

        .register-link {
            text-align: center;
            font-size: 0.88rem;
            color: var(--text-muted);
        }

        .register-link a {
            color: var(--primary);
            font-weight: 600;
            text-decoration: none;
            margin-left: 4px;
        }

        .register-link a:hover {
            text-decoration: underline;
        }

        @media (max-width: 480px) {
            .login-body {
                padding: 22px 18px;
            }

            .login-header h1 {
                font-size: 1.3rem;
            }
        }
    </style>
</head>
<body>

<div class="login-container">
    <div class="login-header">
        <h1>CareerConnect</h1>
        <p>Student Portal Login</p>
    </div>

    <div class="login-body">
        <% if ("true".equals(request.getParameter("registered"))) { %>
            <div class="alert alert-success">
                Registration successful! Please log in with your email and password.
            </div>
        <% } %>

        <% if ("true".equals(request.getParameter("logout"))) { %>
            <div class="alert alert-info">
                You have been logged out securely.
            </div>
        <% } %>

        <% if ("unauthorized".equals(request.getParameter("error"))) { %>
            <div class="alert alert-warning">
                Please log in first to access the student dashboard.
            </div>
        <% } %>

        <%
            String errorMessage = (String) request.getAttribute("errorMessage");
            if (errorMessage != null && !errorMessage.trim().isEmpty()) {
        %>
            <div class="alert alert-error">
                <%= errorMessage %>
            </div>
        <% } %>

        <form id="loginForm" action="${pageContext.request.contextPath}/login" method="post">
            <div class="form-group">
                <label for="email">Email Address</label>
                <input
                    type="email"
                    id="email"
                    name="email"
                    class="form-control"
                    placeholder="student@college.edu"
                    value="<%= request.getAttribute("enteredEmail") != null ? request.getAttribute("enteredEmail") : "" %>"
                    required
                >
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <div class="input-wrapper">
                    <input
                        type="password"
                        id="password"
                        name="password"
                        class="form-control password-input"
                        placeholder="Enter your password"
                        required
                    >
                    <button type="button" id="togglePasswordBtn" class="toggle-btn">Show</button>
                </div>
            </div>

            <button type="submit" class="btn-submit">Login</button>
        </form>

        <div class="divider"></div>

        <div class="register-link">
            New student?
            <a href="${pageContext.request.contextPath}/register">Register here</a>
        </div>
    </div>
</div>

<script>
    const toggleBtn = document.getElementById("togglePasswordBtn");
    const passwordField = document.getElementById("password");
    const loginForm = document.getElementById("loginForm");

    toggleBtn.addEventListener("click", function () {
        if (passwordField.type === "password") {
            passwordField.type = "text";
            toggleBtn.textContent = "Hide";
        } else {
            passwordField.type = "password";
            toggleBtn.textContent = "Show";
        }
    });

    loginForm.addEventListener("submit", function (event) {
        const emailVal = document.getElementById("email").value.trim();
        const passVal = passwordField.value.trim();

        if (!emailVal || !passVal) {
            event.preventDefault();
            alert("Please enter both email and password.");
        }
    });
</script>

</body>
</html>