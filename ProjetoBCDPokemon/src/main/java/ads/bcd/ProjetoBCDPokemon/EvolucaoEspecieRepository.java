package ads.bcd.ProjetoBCDPokemon;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EvolucaoEspecieRepository extends CrudRepository<EvolucaoEspecie, Integer> {
    Optional<EvolucaoEspecie> findByIdEspecieAtual(Especie idEspecieAtual);
}