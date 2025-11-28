package com.challenge.crytptografy.model;

import com.challenge.crytptografy.util.EncryptionConverter;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_sensitive_data")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SensitiveData {
    @Id
    @GeneratedValue
    private Long id;
    @Convert(converter = EncryptionConverter.class)
    @Column(name = "user_document", nullable = false)
    private String userDocument;
    @Convert(converter = EncryptionConverter.class)
    @Column(name = "credit_card_token", nullable = false)
    private String creditCardToken;
    @Column(name = "value_credit_card", nullable = false)
    private Double valueCreditCard;
}
