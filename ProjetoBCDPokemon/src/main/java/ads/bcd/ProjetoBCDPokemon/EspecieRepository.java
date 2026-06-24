package ads.bcd.ProjetoBCDPokemon;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EspecieRepository extends CrudRepository<Especie, Integer> {
    Iterable<Especie> findByRaridadeIgnoreCase(String raridade);
    Iterable<Especie> findByIdGrupo_Id(Integer idGrupo);
    Iterable<Especie> findByIdGrupo_NomeIgnoreCase(String nomeGrupo);
}