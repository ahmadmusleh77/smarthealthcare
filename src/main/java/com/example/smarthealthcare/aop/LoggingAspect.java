package com.example.smarthealthcare.aop;

import com.example.smarthealthcare.dto.AppointmentDtos;
import com.example.smarthealthcare.dto.PrescriptionDtos;
import com.example.smarthealthcare.model.Appointment;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* com.example.smarthealthcare.service.AppointmentService.book(..))")
    public void booking(){}

    @Pointcut("execution(* com.example.smarthealthcare.service.AppointmentService.cancel(..))")
    public void cancelling(){}

    @Pointcut("execution(* com.example.smarthealthcare.service.PrescriptionService.addPrescription(..))")
    public void prescription(){}

    @AfterReturning(pointcut = "booking()", returning = "result")
    public void onBooked(JoinPoint jp, Object result) {
        Appointment appt = (Appointment) result;
        log.info("AOP: Appointment booked for doctorId={} patientId={} at {}",
                appt.getDoctor().getId(), appt.getPatient().getId(), appt.getStartTime());
    }

    @AfterReturning("cancelling()")
    public void onCancelled(JoinPoint jp) {
        Object[] args = jp.getArgs();
        log.info("AOP: Appointment cancellation doctorId={} startTime={}", args[0], args[1]);
    }

    @AfterReturning(pointcut = "prescription()", returning = "result")
    public void onPrescription(Object result) {
        log.info("AOP: Prescription created id={}", result);
    }
}
