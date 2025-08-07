package com.vsedoctora.patient.auth.infrastructure;

import com.vsedoctora.patient.auth.infrastructure.dto.Token;
import com.vsedoctora.patient.patient.infrastructure.PatientMapper;
import com.vsedoctora.patient.patient.infrastructure.PatientSerivce;
import com.vsedoctora.patient.auth.infrastructure.dto.JWTRequest;
import com.vsedoctora.patient.auth.infrastructure.dto.LoginPatientInfo;
import com.vsedoctora.patient.auth.infrastructure.dto.RegisterPatientRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AuthController {
    private final JwtService jwtService;
    private final PatientSerivce patientSerivce;
    private final AuthenticationManager authenticationManager;
    private final PatientMapper patientMapper;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public JWTRequest reg(@RequestBody RegisterPatientRequest request){

        Long id = patientSerivce.save(patientMapper.fromRegisterPatientRequestToEntity(request));
        String JWT = jwtService.generateToken(request.getLogin(), id);
        return new JWTRequest(JWT, id);
    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public JWTRequest login(@RequestBody LoginPatientInfo login){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(login.getLogin(), login.getPassword()));
        PatientUserDetails user = (PatientUserDetails)authentication.getPrincipal();
        Long patientId = user.getPatientId();
        return new JWTRequest(jwtService.generateToken(login.getLogin(), patientId), patientId);
    }

    @PostMapping("/jwt")
    @ResponseStatus(HttpStatus.OK)
    public Boolean isValidJwt(@RequestBody Token jwt){
        return jwtService.validateAccessToken(jwt.getJwt());
    }



}
