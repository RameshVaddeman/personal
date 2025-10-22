<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Company Registration Form</title>

</head>
<body>

<h2>Company Registration Form</h2>



           <!-- <label>Company Name:</label>
            <input type="text" id="comName" value="Ptg" name="comName" placeholder="Enter company name" required>
            <label>Company Registration No:</label>
            <input type="text" id="comNum" value="a1" name="comNum" placeholder="e.g., ABC1234" required>	-->
		
<form id="addressForm" action="addressSave" method="post">
			   
			   <label>Company Name:</label>
	           <input type="text" id="comName" value="Ptg" name="comName" placeholder="Enter company name" required>
	           <label>Company Registration No:</label>
	           <input type="text" id="comNum" value="a1" name="comNum" placeholder="e.g., ABC1234" required>	<br><br>
		
			   <h1>Company Address</h1> 
			   
                Type : <input type="text" id="type" value="aaaa"   name="type" placeholder="Type (e.g. Head Office)">
                HouseNo : <input type="text" id="houseNo" value="aaaa"   name="houseNo" placeholder="Room No">
                street :<input type="text" id="street" value="aaaa"   name="street" placeholder="Street"> <br>
                landmark :<input type="text" id="landmark" value="aaaa"   name="landmark" placeholder="Landmark">
                city : <input type="text" id="city" value="aaaa"   name="city" placeholder="City">
                state : <input type="text" id="state" value="aaaa"   name="state" placeholder="State"><br>
                country : <input type="text"  id="country" value="aaaa"   name="country" placeholder="Country">
                zip : <input type="text" id="zipCode"  value="aaaa"   name="zipCode" placeholder="ZIP Code"><br>

		<input type="button" value="Remove User" onclick="setActionAndSubmit('remove')" />
		<input type="button" value="Add Another Address" onclick="setActionAndSubmit('add')" />
</form>
<form id="personForm" action="savePerson" method="post">
        <h2>HR Details</h2>
		
                firstName : <input type="text" id="firstName" value="aaaa" name="firstName" value="aaaa"  placeholder="First Name">
                middleName : <input type="text" id="middleName" value="aaaa"  name="middleName" placeholder="Middle Name"><br>
                lastName : <input type="text" id="lastName" value="aaaa" name="lastName" placeholder="Last Name">
                userName : <input type="text" id="userName" value="aaaa" name="userName" placeholder="Username"><br>
               gender : <select id="gender" name="gender" >
                    <option value="--">Select Gender</option>
                    <option>Male</option>
                    <option>Female</option>
                    <option>Other</option>
                </select>
                DOB : <input type="date" id="dob" value="aaaa" name="dob"><br>
				Email : <input type="email" id="email" value="aaaa" name="email" placeholder="Email">
				<input type="button" value="Remove User" onclick="setActionAndSubmitPerson('remove')" />
				<input type="button" value="Add Another Address" onclick="setActionAndSubmitPerson('add')" />
</form>

<script type="text/javascript">

	
	function myfun(){
		console.log("myfun");
	}
	
	function setActionAndSubmit(actionType) {
		console.log("came to setActionAndSubmit");
		
		var form = document.getElementById('addressForm');

	    if (actionType === 'remove') {
	        form.action = 'addressRemove'; // Change this URL to your remove action URL
	        form.submit();
	    } else if (actionType === 'add') {
	        form.action = 'addressSave'; // This stays as the default action for adding address
	        form.submit();
	    }
	}
	
	function setActionAndSubmitPerson(actionType) {
			console.log("came to setActionAndSubmitPerson");
			
			var form = document.getElementById('personForm');
			
			 var oldComNameInputs = form.querySelectorAll('input[name="comName"]');
			 oldComNameInputs.forEach(input => input.remove());

			 var oldComNumInputs = form.querySelectorAll('input[name="comNum"]');
			 oldComNumInputs.forEach(input => input.remove());
			
			var comNum=null; var comName=null;
			comNum = document.getElementById("comNum").value;
			 comName = document.getElementById("comName").value;
			
			
			var hiddenComName = document.createElement("input");
			    hiddenComName.setAttribute("type", "hidden");
			    hiddenComName.setAttribute("name", "comName");
			    hiddenComName.setAttribute("value", comName);
			    form.appendChild(hiddenComName);

			    // Add hidden input for comNum
			    var hiddenComNum = document.createElement("input");
			    hiddenComNum.setAttribute("type", "hidden");
			    hiddenComNum.setAttribute("name", "comNum");
			    hiddenComNum.setAttribute("value", comNum);
			    form.appendChild(hiddenComNum);
			

				    if (actionType === 'remove') {
				        form.action = 'personRemove'; // Change this URL to your remove action URL
				        form.submit();
				    } else if (actionType === 'add') {
				        form.action = 'personSave'; // This stays as the default action for adding address
				        form.submit();
				    }

		   
		}
	
</script>

</body>
</html>