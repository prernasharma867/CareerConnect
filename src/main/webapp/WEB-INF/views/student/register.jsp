
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Registration | CareerConnect</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5 mb-5">
    <div class="row justify-content-center">
        <div class="col-md-7 col-lg-6">

            <div class="card shadow border-0">
                <div class="card-body p-4">

                    <h2 class="text-center mb-2">CareerConnect</h2>
                    <p class="text-center text-muted mb-4">
                        Create your student account
                    </p>

                    <form action="${pageContext.request.contextPath}/register"
                          method="post">

                        <div class="mb-3">
                            <label class="form-label">Full Name</label>
                            <input type="text" name="fullName"
                                   class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Email</label>
                            <input type="email" name="email"
                                   class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Password</label>
                            <input type="password" name="password"
                                   class="form-control" minlength="8"
                                   required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">College</label>
                            <input type="text" name="college"
                                   class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Degree</label>
                            <input type="text" name="degree"
                                   class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Branch</label>
                            <input type="text" name="branch"
                                   class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Graduation Year</label>
                            <input type="number" name="graduationYear"
                                   class="form-control" min="2020"
                                   max="2035" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Skills</label>
                            <input type="text" name="skills"
                                   class="form-control"
                                   placeholder="Java, HTML, CSS, SQL">
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Phone</label>
                            <input type="tel" name="phone"
                                   class="form-control">
                        </div>

                        <button type="submit"
                                class="btn btn-primary w-100">
                            Create Account
                        </button>

                    </form>

                </div>
            </div>

        </div>
    </div>
</div>

</body>
</html>
