<!DOCTYPE html>
<html>
<head>

<title>Report Bug</title>

<script src="https://cdn.tailwindcss.com"></script>

</head>

<body class="bg-gray-200 flex justify-center items-center h-screen">

<div class="bg-white p-8 rounded shadow w-96">

<h2 class="text-xl font-bold mb-4">Report Bug</h2>

<form action="reportBug" method="post">

<input type="text" name="title"
placeholder="Bug Title"
class="border p-2 w-full mb-3">

<textarea name="description"
placeholder="Bug Description"
class="border p-2 w-full mb-3"></textarea>

<select name="priority"
class="border p-2 w-full mb-3">

<option>Low</option>
<option>Medium</option>
<option>High</option>

</select>

<button class="bg-red-500 text-white w-full p-2 rounded">
Submit Bug
</button>

</form>

</div>

</body>
</html>