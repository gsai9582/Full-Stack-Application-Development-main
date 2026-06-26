<?php
$db = new PDO('sqlite:student.db');
$db->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);

// Create table if not exists
$db->exec("CREATE TABLE IF NOT EXISTS students (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    email TEXT NOT NULL,
    dob TEXT NOT NULL,
    department TEXT NOT NULL,
    phone TEXT NOT NULL
)");

$msg='';
if($_SERVER['REQUEST_METHOD']==='POST'){
    $name=$_POST['name'];
    $email=$_POST['email'];
    $dob=$_POST['dob'];
    $department=$_POST['department'];
    $phone=$_POST['phone'];

    $stmt = $db->prepare("INSERT INTO students(name,email,dob,department,phone) VALUES (?,?,?,?,?)");
    $stmt->execute([$name, $email, $dob, $department, $phone]);
    $msg="Student registered successfully.";
}

$result = $db->query("SELECT * FROM students ORDER BY id DESC");
?>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Student Registration</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
<div class="container">
<h1>Student Registration Form</h1>
<?php if($msg!=''): ?><p class="msg"><?php echo $msg; ?></p><?php endif; ?>

<form method="POST">
<label>Name</label>
<input type="text" name="name" required>

<label>Email</label>
<input type="email" name="email" required>

<label>Date of Birth</label>
<input type="date" name="dob" required>

<label>Department</label>
<select name="department" required>
<option value="">Select Department</option>
<option>CSE</option>
<option>ECE</option>
<option>EEE</option>
<option>MECH</option>
<option>CIVIL</option>
</select>

<label>Phone</label>
<input type="tel" name="phone" pattern="[0-9]{10}" required>

<button type="submit">Register</button>
</form>

<h2>Registered Students</h2>
<table>
<tr>
<th>ID</th><th>Name</th><th>Email</th><th>DOB</th><th>Department</th><th>Phone</th>
</tr>
<?php while($row=$result->fetch(PDO::FETCH_ASSOC)): ?>
<tr>
<td><?php echo $row['id']; ?></td>
<td><?php echo $row['name']; ?></td>
<td><?php echo $row['email']; ?></td>
<td><?php echo $row['dob']; ?></td>
<td><?php echo $row['department']; ?></td>
<td><?php echo $row['phone']; ?></td>
</tr>
<?php endwhile; ?>
</table>
</div>
</body>
</html>