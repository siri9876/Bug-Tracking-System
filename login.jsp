<!DOCTYPE html>
<html>
<head>

<title>Login</title>

<script src="https://cdn.tailwindcss.com"></script>

</head>

<body class="bg-gray-200 flex justify-center items-center h-screen">

<div class="bg-white p-8 rounded shadow w-80">

<h2 class="text-2xl mb-4 font-bold text-center">Login</h2>

<form action="login" method="post">

<input type="email" name="email"
placeholder="Email"
class="border p-2 w-full mb-3">

<input type="password" name="password"
placeholder="Password"
class="border p-2 w-full mb-3">

<button class="bg-blue-500 text-white w-full p-2 rounded">
Login
</button>

</form>

</div>

</body>
</html>