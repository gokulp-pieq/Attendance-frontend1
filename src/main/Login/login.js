document.getElementById("loginForm").addEventListener("submit", async function (event) {
    event.preventDefault(); // Prevent form refresh

    // Get form values
    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();


    try {
        // API call
        const response = await fetch("http://localhost:8080/employee/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                userName: username,
                password: password
            })
        });

        // Handle API response
        if (response.ok) {
            const data = await response.json();
            alert("Login successful! Welcome " + username);
            console.log("API Response:", data);
        } else {
    let errorText = "Login failed.";
    try {
        const errorData = await response.json();
        if (errorData && typeof errorData === "object") {
            errorText = errorData.message || JSON.stringify(errorData);
        }
    } catch {
        errorText = await response.text(); // fallback if not JSON
    }
    alert(errorText)
}
    } catch (error) {
        console.error("Error:", error);
    }
});
