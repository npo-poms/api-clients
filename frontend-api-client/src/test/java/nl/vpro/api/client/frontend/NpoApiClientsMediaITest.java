/*
 * Copyright (C) 2014 All rights reserved
 * VPRO The Netherlands
 */
package nl.vpro.api.client.frontend;

import lombok.extern.slf4j.Slf4j;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;


import nl.vpro.domain.api.media.*;
import nl.vpro.domain.api.profile.exception.ProfileNotFoundException;
import nl.vpro.jackson3.Jackson3Mapper;

import static org.assertj.core.api.Assertions.assertThat;


/**
 * @author Michiel Meeuwissen
 * @since 4.3
 */
@Slf4j
class NpoApiClientsMediaITest {

    private static NpoApiClients clients;

    @BeforeAll
    static void setUp() {
        clients = NpoApiClients.configured().trustAll(true).build();
        System.out.println("Testing with " + clients);
    }

    @Test
    void testDescendants() throws ProfileNotFoundException {
        MediaForm form =
            MediaFormBuilder.form().build();

        log.info(Jackson3Mapper.getLenientInstance().writer().writeValueAsString(form));

        MediaSearchResult result = clients.getMediaService().findDescendants(form, "POMS_S_NTR_3779230", null, null, 0L, 4);

        assertThat(result.asList()).hasSize(4);

    }


    @Test
    void testFindInProfile() throws ProfileNotFoundException {
        MediaForm form =
            MediaFormBuilder.form().build();

        log.info(Jackson3Mapper.getLenientInstance().writer().writeValueAsString(form));

        MediaSearchResult result = clients.getMediaService().find(form, "netinnl", null, 0L, 10);

        assertThat(result.asList()).hasSize(10);

    }


    @Test
    void testDescendantsProperties() throws ProfileNotFoundException {
        MediaForm form =
            MediaFormBuilder.form().build();

        log.info(Jackson3Mapper.getLenientInstance().writer().writeValueAsString(form));
        clients.setProperties("none");

        MediaSearchResult result = clients.getMediaService().findDescendants(form, "POMS_S_EO_179639", null, null, 0L, 4);

        assertThat(result.asList()).hasSize(4);

    }

}
