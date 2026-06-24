package ads.bcd.ProjetoBCDPokemon;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EspecieService {

    @Autowired
    private EspecieRepository especieRepository;

    @Autowired
    private GrupoRepository grupoRepository;

    @Autowired
    private EvolucaoEspecieRepository evolucaoEspecieRepository;

    @Transactional
    public Especie cadastrarEspecie(String nome, Integer ataqueBase, Integer defesaBase, Integer hpBase, String raridade, Integer vitoriaEvolucao, Integer idGrupo) {
        Grupo grupo = grupoRepository.findById(idGrupo)
                .orElseThrow(() -> new IllegalArgumentException("Grupo não encontrado para o ID: " + idGrupo));

        Especie novaEspecie = new Especie();
        novaEspecie.setNome(nome);
        novaEspecie.setAtaqueBase(ataqueBase);
        novaEspecie.setDefesaBase(defesaBase);
        novaEspecie.setHpBase(hpBase);
        novaEspecie.setRaridade(raridade);
        novaEspecie.setVitoriaEvolucao(vitoriaEvolucao);
        novaEspecie.setIdGrupo(grupo);

        return especieRepository.save(novaEspecie);
    }

    @Transactional(readOnly = true)
    public Iterable<Especie> listarEspecies() {
        Iterable<Especie> especies = especieRepository.findAll();
        // Inicializa o proxy Lazy do Grupo dentro da transação para evitar LazyInitializationException
        especies.forEach(e -> e.getIdGrupo().getNome());
        return especies;
    }

    @Transactional
    public Especie atualizarEspecie(Integer id, String novoNome, Integer novoAtaque, Integer novaDefesa, Integer novoHp) {
        Especie especie = especieRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Espécie não encontrada para o ID: " + id));

        if (novoNome != null && !novoNome.trim().isEmpty()) {
            especie.setNome(novoNome);
        }
        if (novoAtaque != null) especie.setAtaqueBase(novoAtaque);
        if (novaDefesa != null) especie.setDefesaBase(novaDefesa);
        if (novoHp != null) especie.setHpBase(novoHp);

        return especieRepository.save(especie);
    }

    @Transactional
    public void deletarEspecie(Integer id) {
        if (!especieRepository.existsById(id)) {
            throw new IllegalArgumentException("Espécie não encontrada para o ID: " + id);
        }
        especieRepository.deleteById(id);
    }

    @Transactional
    public EvolucaoEspecie registrarEvolucao(Integer idAtual, Integer idProxima) {
        Especie especieAtual = especieRepository.findById(idAtual)
                .orElseThrow(() -> new IllegalArgumentException("Espécie atual não encontrada para o ID: " + idAtual));
        Especie especieProxima = especieRepository.findById(idProxima)
                .orElseThrow(() -> new IllegalArgumentException("Espécie próxima não encontrada para o ID: " + idProxima));

        EvolucaoEspecie evolucao = new EvolucaoEspecie();
        evolucao.setIdEspecieAtual(especieAtual);
        evolucao.setIdEspecieProxima(especieProxima);
        
        return evolucaoEspecieRepository.save(evolucao);
    }

    @Transactional(readOnly = true)
    public Iterable<Especie> consultarPorRaridade(String raridade) {
        Iterable<Especie> especies = especieRepository.findByRaridadeIgnoreCase(raridade);
        especies.forEach(e -> e.getIdGrupo().getNome());
        return especies;
    }

    @Transactional(readOnly = true)
    public Iterable<Especie> consultarPorGrupo(String nomeGrupo) {
        Iterable<Especie> especies = especieRepository.findByIdGrupo_NomeIgnoreCase(nomeGrupo);
        especies.forEach(e -> e.getIdGrupo().getNome());
        return especies;
    }
}
