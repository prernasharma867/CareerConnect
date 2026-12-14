<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Dashboard | CareerConnect</title>
    <style>
        :root {
            --primary: #1e3a8a;
            --primary-dark: #172554;
            --bg-page: #f1f5f9;
            --card-bg: #ffffff;
            --text-main: #0f172a;
            --text-muted: #64748b;
            --border-color: #e2e8f0;
            --danger: #dc2626;
            --danger-dark: #b91c1c;
        }

        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
        }

        body {
            font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
            background-color: var(--bg-page);
            color: var(--text-main);
            min-height: 100vh;
        }

        .navbar {
            background-color: var(--primary);
            color: #ffffff;
            padding: 16px 28px;
            display: flex;
            align-items: center;
            justify-content: space-between;
            box-shadow: 0 2px 10px rgba(15, 23, 42, 0.12);
        }

        .navbar-brand {
            font-size: 1.25rem;
            font-weight: 700;
            letter-spacing: 0.3px;
        }

        .navbar-right {
            display: flex;
            align-items: center;
            gap: 16px;
        }

        .student-badge {
            background-color: rgba(255, 255, 255, 0.16);
            padding: 6px 12px;
            border-radius: 999px;
            font-size: 0.85rem;
        }

        .logout-btn {
            background-color: var(--danger);
            color: #ffffff;
            text-decoration: none;
            padding: 8px 14px;
            border-radius: 6px;
            font-size: 0.9rem;
            font-weight: 600;
            transition: background-color 0.2s ease;
        }

        .logout-btn:hover {
            background-color: var(--danger-dark);
        }

        .container {
            max-width: 960px;
            margin: 32px auto;
            padding: 0 20px;
        }

        .welcome-card {
            background-color: var(--card-bg);
            border: 1px solid var(--border-color);
            border-radius: 12px;
            padding: 24px;
            margin-bottom: 24px;
            box-shadow: 0 4px 14px rgba(15, 23, 42, 0.05);
        }

        .welcome-card h1 {
            font-size: 1.6rem;
            color: var(--primary);
            margin-bottom: 8px;
        }

        .welcome-card p {
            color: var(--text-muted);
            font-size: 0.98rem;
            line-height: 1.5;
        }

        .info-grid {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 18px;
        }

        .info-card {
            background-color: var(--card-bg);
            border: 1px solid var(--border-color);
            border-radius: 12px;
            padding: 20px;
            box-shadow: 0 4px 12px rgba(15, 23, 42, 0.04);
        }

        .info-label {
            font-size: 0.8rem;
            text-transform: uppercase;
            color: var(--text-muted);
            font-weight: 700;
            margin-bottom: 6px;
        }

        .info-value {
            font-size: 1.05rem;
            font-weight: 600;
            color: var(--text-main);
            word-break: break-word;
        }

        @media (max-width: 768px) {
            .info-grid {
                grid-template-columns: 1fr;
            }

            .navbar {
                flex-direction: column;
                gap: 12px;
                text-align: center;
            }
        }
    </style>
</head>
<body>

<nav class="navbar">
    <div class="navbar-brand">CareerConnect</div>
    <div class="navbar-right">
        <span class="student-badge">
            Role: <%= request.getAttribute("role") != null ? request.getAttribute("role") : "STUDENT" %>
        </span>
        <a href="${pageContext.request.contextPath}/logout" class="logout-btn">Logout</a>
    </div>
</nav>

<main class="container">
    <section class="welcome-card">
        <h1>Welcome, <%= request.getAttribute("fullName") != null ? request.getAttribute("fullName") : "Student" %>!</h1>
        <p>
            You are logged in to your CareerConnect student portal. Here you can manage your placement profile,
            track internship applications, and explore opportunities.
        </p>
    </section>

    <section class="info-grid">
        <div class="info-card">
            <div class="info-label">Student Name</div>
            <div class="info-value"><%= request.getAttribute("fullName") != null ? request.getAttribute("fullName") : "-" %></div>
        </div>
        <div class="info-card">
            <div class="info-label">Email Address</div>
            <div class="info-value"><%= request.getAttribute("email") != null ? request.getAttribute("email") : "-" %></div>
        </div>
        <div class="info-card">
            <div class="info-label">Account Role</div>
            <div class="info-value"><%= request.getAttribute("role") != null ? request.getAttribute("role") : "STUDENT" %></div>
        </div>
    </section>
</main>

</body>
</html>