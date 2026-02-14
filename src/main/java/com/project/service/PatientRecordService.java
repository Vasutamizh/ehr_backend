package com.project.service;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.stereotype.Service;

import com.project.models.Patient;
import com.project.models.PatientRecord;
import com.project.models.User;
import com.project.repositories.PatientRecordRepository;
import com.project.repositories.PatientRepository;
import com.project.repositories.UserRepository;

import java.security.spec.*;
import java.util.Base64;
import javax.crypto.Cipher;

import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;


@Service
public class PatientRecordService {

    static {
        Security.addProvider(new BouncyCastleProvider()); // Register once
    }

    private final PatientRecordRepository recordRepository;
    private final UserRepository userRepository;
    private final PatientRepository patientRepository;

    public PatientRecordService(PatientRepository patientRepository, PatientRecordRepository recordRepository, UserRepository userRepository) {
        this.recordRepository = recordRepository;
        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
    }

    public PatientRecord saveRecord(Long patientId, String data, String username) throws Exception {
            
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        User user = userRepository.findByUsername(username);

        byte[] publicBytes = Base64.getDecoder().decode(user.getPublicKey());
        KeyFactory keyFactory = KeyFactory.getInstance("EC");
        PublicKey publicKey = keyFactory.generatePublic(new X509EncodedKeySpec(publicBytes));

        Cipher cipher = Cipher.getInstance("ECIES", BouncyCastleProvider.PROVIDER_NAME);

        cipher.init(Cipher.ENCRYPT_MODE, publicKey);

        String encrypted = Base64.getEncoder()
                .encodeToString(cipher.doFinal(data.getBytes()));

        PatientRecord record = new PatientRecord();
        record.setPatient(patient);
        record.setEncryptedData(encrypted);

        return recordRepository.save(record);
    }

    public String viewRecord(Long id, String username) throws Exception {

        PatientRecord record = recordRepository.findById(id).orElseThrow();
        User user = userRepository.findByUsername(username);

        byte[] privateBytes = Base64.getDecoder().decode(user.getPrivateKey());
        KeyFactory keyFactory = KeyFactory.getInstance("EC");
        PrivateKey privateKey = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(privateBytes));

        Cipher cipher = Cipher.getInstance("ECIES");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);

        return new String(cipher.doFinal(
                Base64.getDecoder().decode(record.getEncryptedData())
        ));
    }
}
