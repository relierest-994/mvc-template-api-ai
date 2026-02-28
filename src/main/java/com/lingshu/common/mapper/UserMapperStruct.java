package com.lingshu.common.mapper;

import com.lingshu.domain.dto.UserSaveDTO;
import com.lingshu.domain.entity.User;
import com.lingshu.domain.vo.UserVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapperStruct {

    UserMapperStruct INSTANCE = Mappers.getMapper(UserMapperStruct.class);

    /**
     * 将 UserSaveDTO 转换为 User
     */
    User toUser(UserSaveDTO dto);

    /**
     * 将 User 转换为 UserVO
     */
    UserVO toUserVO(User user);

}
