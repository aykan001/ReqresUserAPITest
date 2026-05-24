package org.example.utils;

import org.example.models.loginmld.LoginResponseModel;
import org.example.models.registermdl.RegisterResponseModel;
import org.example.models.updateUsermdl.UpdateUserResponseModel;
import org.example.models.usermdl.UserResponseModel;
import org.example.models.usersmdl.UsersResponseModel;
import org.example.models.usersmdl.response.ResponseData;

import static org.junit.Assert.*;

public class ResponseValidator {
    public static void validateUserResponseModel(UserResponseModel model){
        assertNotNull(model);

        assertNotNull(model.getData());

        assertNotNull(model.getData().getId());
        assertNotNull(model.getData().getEmail());
        assertNotNull(model.getData().getFirst_name());
        assertNotNull(model.getData().getLast_name());
        assertNotNull(model.getData().getAvatar());

        assertNotNull(model.getSupport());
        assertNotNull(model.getSupport().getUrl());
        assertNotNull(model.getSupport().getText());

        assertNotNull(model.get_meta());
        assertNotNull(model.get_meta().getPowered_by());
        assertNotNull(model.get_meta().getDocs_url());
        assertNotNull(model.get_meta().getUpgrade_url());
        assertNotNull(model.get_meta().getExample_url());
        assertNotNull(model.get_meta().getVariant());
        assertNotNull(model.get_meta().getMessage());
        assertNotNull(model.get_meta().getCta());
        assertNotNull(model.get_meta().getContext());

        assertNotNull(model.get_meta().getCta().getLabel());
        assertNotNull(model.get_meta().getCta().getUrl());

    }

    public static void validateUsersResponseModel(UsersResponseModel model){

        assertNotNull(model);

        assertTrue(model.getPage() > 0);
        assertTrue(model.getPer_page() > 0);
        assertTrue(model.getTotal() > 0);

        assertNotNull(model.getData());
        assertFalse(model.getData().isEmpty());

        for (ResponseData users : model.getData()) {

            assertNotNull(users.getId());
            assertNotNull(users.getEmail());
            assertNotNull(users.getFirst_name());
            assertNotNull(users.getLast_name());
            assertNotNull(users.getAvatar());

        }

        assertNotNull(model.getSupport());
        assertNotNull(model.getSupport().getUrl());
        assertNotNull(model.getSupport().getText());

        assertNotNull(model.get_meta());
        assertNotNull(model.get_meta().getPowered_by());
        assertNotNull(model.get_meta().getDocs_url());
        assertNotNull(model.get_meta().getUpgrade_url());
        assertNotNull(model.get_meta().getExample_url());
        assertNotNull(model.get_meta().getVariant());
        assertNotNull(model.get_meta().getMessage());
        assertNotNull(model.get_meta().getCta());
        assertNotNull(model.get_meta().getContext());

        assertNotNull(model.get_meta().getCta().getLabel());
        assertNotNull(model.get_meta().getCta().getUrl());
    }
    public static void validateRegisterResponseModel(RegisterResponseModel model){
        assertNotNull(model);

        assertNotNull(model.getId());
        assertNotNull(model.getToken());
        assertNotNull(model.get_meta());
        assertNotNull(model.get_meta().getPowered_by());
        assertNotNull(model.get_meta().getDocs_url());
        assertNotNull(model.get_meta().getUpgrade_url());
        assertNotNull(model.get_meta().getExample_url());
        assertNotNull(model.get_meta().getVariant());
        assertNotNull(model.get_meta().getMessage());
        assertNotNull(model.get_meta().getContext());
        assertNotNull(model.get_meta().getContext());

        assertNotNull(model.get_meta().getCta().getLabel());
        assertNotNull(model.get_meta().getCta().getUrl());

    }

    public static void validateLoginResponseModel(LoginResponseModel model){

        assertNotNull(model);
        assertNotNull(model.getToken());
        assertNotNull(model.get_meta());
        assertNotNull(model.get_meta().getPowered_by());
        assertNotNull(model.get_meta().getDocs_url());
        assertNotNull(model.get_meta().getUpgrade_url());
        assertNotNull(model.get_meta().getExample_url());
        assertNotNull(model.get_meta().getVariant());
        assertNotNull(model.get_meta().getMessage());
        assertNotNull(model.get_meta().getCta());
        assertNotNull(model.get_meta().getContext());

        assertNotNull(model.get_meta().getCta().getLabel());
        assertNotNull(model.get_meta().getCta().getUrl());

    }
    public static void validateUpdateUserRepsonseModel(UpdateUserResponseModel model){
        assertNotNull(model);
        assertNotNull(model.getName());
        assertNotNull(model.getJob());
        assertNotNull(model.getUpdatedAt());
        assertNotNull(model.get_meta());

        assertNotNull(model.get_meta().getPowered_by());
        assertNotNull(model.get_meta().getDocs_url());
        assertNotNull(model.get_meta().getUpgrade_url());
        assertNotNull(model.get_meta().getExample_url());
        assertNotNull(model.get_meta().getVariant());
        assertNotNull(model.get_meta().getMessage());
        assertNotNull(model.get_meta().getCta());
        assertNotNull(model.get_meta().getContext());

        assertNotNull(model.get_meta().getCta().getLabel());
        assertNotNull(model.get_meta().getCta().getUrl());
    }
}