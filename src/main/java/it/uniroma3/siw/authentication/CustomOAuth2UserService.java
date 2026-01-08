package it.uniroma3.siw.authentication;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import it.uniroma3.siw.model.Credentials;
import it.uniroma3.siw.model.Membro;
import it.uniroma3.siw.repository.CredentialsRepository;
import it.uniroma3.siw.repository.MembroRepository;

/**
 * Servizio OAuth2 per login con Google.
 * 
 * IMPORTANTE: Non crea nuovi account automaticamente!
 * L'account Google deve essere prima collegato da un membro esistente.
 * 
 * Flusso:
 * 1. Admin crea membro con credenziali locali
 * 2. Membro accede e collega il suo account Google dal profilo
 * 3. Da quel momento può accedere con Google
 */
@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private CredentialsRepository credentialsRepository;

    @Autowired
    private MembroRepository membroRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oauth2User = super.loadUser(userRequest);

        String googleEmail = oauth2User.getAttribute("email");

        // Cerca un membro con questo Google email collegato
        Optional<Membro> membroOpt = membroRepository.findByGoogleEmail(googleEmail);

        if (membroOpt.isEmpty()) {
            // Nessun account ha questo Google collegato
            throw new OAuth2AuthenticationException(
                    new OAuth2Error("account_not_linked"),
                    "Nessun account è collegato a questo account Google. " +
                            "Accedi prima con username/password e collega il tuo account Google dal profilo.");
        }

        Membro membro = membroOpt.get();

        // Trova le credenziali associate a questo membro
        Credentials credentials = credentialsRepository.findByMembro(membro)
                .orElseThrow(() -> new OAuth2AuthenticationException(
                        new OAuth2Error("credentials_not_found"),
                        "Credenziali non trovate per questo membro."));

        // Verifica che il membro sia attivo
        if (!Boolean.TRUE.equals(membro.getAttivo())) {
            throw new OAuth2AuthenticationException(
                    new OAuth2Error("account_disabled"),
                    "L'account è stato disattivato. Contatta la reception.");
        }

        // Aggiorna il provider OAuth
        if (membro.getOauthProvider() == null || !membro.getOauthProvider().equals("GOOGLE")) {
            membro.setOauthProvider("GOOGLE");
            membroRepository.save(membro);
        }

        return new CustomUserDetails(credentials, oauth2User.getAttributes());
    }
}
