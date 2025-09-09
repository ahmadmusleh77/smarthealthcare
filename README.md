# Smart Healthcare Appointment System

Spring Boot 3.5.5 (Java 21) app to manage doctors, patients, appointments, and prescriptions (MongoDB). Includes JWT security, AOP logging, Hibernate L2 cache (Ehcache via JCache), and tests.

## Quick start

1. **Databases**
   - MySQL: create database `smart_health` and update credentials in `src/main/resources/application.yml`.
   - MongoDB: run local `mongod` (default port 27017). Database `smart_health` will be used automatically.

2. **Run**

```bash
mvn -U clean package
java -jar target/smart-healthcare-1.0.0.jar
```

or

```bash
mvn spring-boot:run
```

3. **Auth**
   - Register: `POST /api/auth/register` with JSON: `{"username":"admin","password":"admin","role":"ADMIN"}`
   - Login: `POST /api/auth/login` → returns `token`

4. **Postman**
   - Import the collection and environment from `/postman/`.
   - Select environment **SmartHealthcare-Local**. Change `active_jwt` to `jwt_admin | jwt_doctor | jwt_patient` as needed.
   - The pre-request script adds the `Authorization: Bearer <token>` header automatically.

## Notes

- Double-booking is prevented by a **unique constraint** on `(doctor_id, start_time)` and by a transactional check in `AppointmentService#book`.
- Doctor entity is L2-cacheable, and search by specialty is cached via Spring Cache (`@Cacheable`).
- AOP logs booking/cancel/prescription events.
