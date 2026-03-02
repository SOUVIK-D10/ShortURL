<div align="center"><h1>ShortURL-The URL Shortener API</h1></div>
<h3>Overview</h3>
This is an api made by <i>Souvik Chatterjee(SOUVIK-D10)</i> as a part of portfolio project. <b>ShortURL</b> is an URL shortener API that let's clients send url and receive shortcode that can be used to shorten an long URL and also track the click count. This project has many features and is built on Java/Spring Boot for scalability.

<h3>Features</h3>
    <list>
    <ol>
    <li>Create shortened URLs with auto-generated unique codes</li>
<li>Support custom short codes starting with '-' with strict validation rules</li>
<li>Redirect short URLs to original destinations</li>
<li>Input validation using regex and Jakarta Bean Validation</li>
<li>Secure API endpoints using Spring Security</li>
<li>Redis Based Cache to boost speed</li>
<li>Database persistence with JPA/Hibernate and uniqueness enforcement</li>
    </ol>
    </list>
<h3>Tech Stack</h3>
<list>
    <ul>
    <li><b>Programming Language:</b> Java 21</li>
<li><b>Framework:</b> Spring Boot, Spring Security, Spring Data JPA</li>
<li><b>Database:</b> MySQL (Primary), Redis (Caching Layer)</li>
<li><b>Build Tool:</b> Maven</li>
<li><b>API Testing:</b> Postman</li>
<li><b>Documentation:</b> HTML-based project documentation</li>
    </ul>
    </list>
<h3>Architecture</h3>

<h4>General</h4>
The API follows RESTful design principles. Internally, it is structured using a layered architecture pattern:
<b>Controller → Service → Repository</b>.
This separation ensures maintainability, scalability, and clean business logic isolation.

<h4>Internal Design</h4>

Base62 encoding is used to generate shortcodes when a custom code is not provided.  
Custom codes must strictly start with '-' and pass validation rules before being accepted.

<br><br>

Pagination logic is implemented for the <b>/all</b> endpoint to return limited records per request.  
To retrieve full details of a specific URL, the client must call <b>/link?id=</b>.  

This approach improves performance and reduces memory usage by limiting payload size, inspired by Hibernate's lazy-loading principles.

<br><br>

DTOs are used to ensure secure and efficient data transfer.  
Validation annotations enforce strict input constraints at the API boundary.

<br><br>

Redis is strategically integrated as a caching layer to improve read performance and reduce database load.  

MySQL serves as the primary persistent database and contains three main tables:
<ul>
<li><b>URL</b> – Stores original and shortened URLs</li>
<li><b>User</b> – Stores authentication credentials</li>
<li><b>RefreshToken</b> – Stores refresh tokens for JWT rotation</li>
</ul>

The tables are linked via <b>userId</b>, maintaining relational integrity while keeping the design loosely coupled for future scalability.

<h4>Security</h4>

Security is implemented using Spring Security with a fully stateless JWT-based authentication system.

Features include:
<ul>
<li>JWT access token authentication</li>
<li>Refresh token mechanism</li>
<li>Refresh token rotation for enhanced security</li>
<li>Secure logout handling</li>
<li>Automatic user identification for protected endpoints</li>
</ul>

<h3>Validation Rules</h3>
<ul>
  <li>Original URL is required – The field must not be null, empty, or contain only whitespace.</li>

  <li>Valid URL format – Must follow proper URI syntax and include a valid domain name.</li>

  <li>Allowed protocols – Only http and https are allowed. Reject ftp, file, javascript, data, and other schemes.</li>

  <li>Maximum URL length – Must not exceed 2048 characters.</li>

  <li>Custom code length (if provided) – Must be between 3 and 20 characters. Must start with '-'</li>

  <li>Custom code allowed characters – Only letters (a–z, A–Z), numbers (0–9), hyphen (-), and underscore (_).</li>

  <li>custom code uniqueness – Custom code must not already exist in the database.</li>

  <li>Expiration date validation – Expiry date must be in the future and within allowed maximum duration (e.g., 1 year).</li>

  <li>Safe redirect response – Redirect using HTTP 302 only</li>
</ul>

<h3>Setup Instructions</h3>
<ul>
  <li>Install Java – Ensure Java 17 or higher is installed on your system.</li>

  <li>Install Maven – Make sure Maven is installed and added to system PATH.</li>

  <li>Create Database – Create a local MySQL database (e.g., url_shortener_db).</li>

  <li>Update Database Configuration – Open application.properties and set:
    <ul>
      <li>spring.datasource.url=jdbc:mysql://localhost:3306/url_shortener_db</li>
      <li>spring.datasource.username=your_username</li>
      <li>spring.datasource.password=your_password</li>
    </ul>
  </li>

  <li>Enable Auto Table Creation – Ensure:
      spring.jpa.hibernate.ddl-auto=update
  </li>

  <li>Run the Application – In project root directory, execute:
      mvn spring-boot:run
  </li>

  <li>Access the Application – Open your browser and visit:
      http://localhost:8080
  </li>
</ul>
<h3>Future Improvements</h3>
<ul>
  <li>Currently supports only HTTP/HTTPS URLs. Will be able to  handle other protocols as well</li>

  <li>No analytics dashboard (click tracking is basic). Analytical features like geo location and other advance analysis will be implemented.</li>

  <li>Will have QR code generation support.</li>

  <li>No link expiration cleanup scheduler.</li>

  <li>No rate limiting implemented yet.</li>

  <li>No spam or malicious URL detection integration.</li>

  <li>A proper UI for usage of the API.</li>

  <li>Currently configured for local development only.</li>
</ul>
<h3>Developer</h3>
<i>Souvik Chatterjee</i>