package org.crudfeed.protocol.dto.account;

public record SignInRequestDto(
        String email,
        String password
) {
    @Override
    public String toString() {
        return "SignInRequestDto[email=" + email + ", password=***]";
    }
}
