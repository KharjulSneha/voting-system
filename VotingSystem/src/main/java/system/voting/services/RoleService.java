package system.voting.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import system.voting.dto.RoleDTO;
import system.voting.entities.Role;
import system.voting.mapper.RoleMapper;
import system.voting.repositories.RoleRepository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;


@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    public RoleDTO createRole(RoleDTO roleDTO){
        Role role = RoleMapper.toEntity(roleDTO);
        return RoleMapper.toDTO(roleRepository.save(role));
    }

    public List<RoleDTO> getAllRoles(){
        List<Role> roles = roleRepository.findAll();

        List<RoleDTO> roleDTOList = roles.stream()
                .map(r -> new RoleDTO(r.getRoleId(), r.getRoleName()))
                .toList();

        return roleDTOList;
    }

    public RoleDTO getRoleById(Integer id){
        return roleRepository.findById(id)
                .map(RoleMapper::toDTO)
                .orElse(null);

    }

    public RoleDTO updateRole(Integer id, RoleDTO roleDTO){
        return roleRepository.findById(id)
                .map(existingRole -> {
                    existingRole.setRoleName(roleDTO.getRoleName());
                    return RoleMapper.toDTO(roleRepository.save(existingRole));
                })
                .orElse(null);
    }


  /*  public RoleDTO updateRole(Integer id, RoleDTO roleDTO) {
        Optional<Role> optionalRole = roleRepository.findById(id);

        if (optionalRole.isPresent()) {
            Role role = optionalRole.get();
            role.setRoleName(roleDTO.getRoleName());
            Role updatedRole = roleRepository.save(role);
            return RoleMapper.toDTO(updatedRole);
        } else {
            return null;
        }
    }*/

    public boolean deleteRole(Integer id){
        if(roleRepository.existsById(id)){
            roleRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
