<html>
<head>
<title>Admin-Signup Page</title>
</head>
<body>
<form action="<%= request.getContextPath() %>/admin-signup-servlet" method="post">

 Enter Name:<input type='text' name='name' placeholder='Enter Your Name'>
 <br/>
 Enter Email:<input type='email' name='email' placeholder='Enter Your Email'>
 <br/>
 Enter Password:<input type='password' name='password' placeholder='Enter Your password'>
 <br/>
 Enter Number:<input type='tel' name='number' placeholder='Enter Your Contact Number'>
 <br/>
 <input type='submit' value='Submit'>
 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
 <input type='reset' value='Cancel'>
</form>
</body>
</html>