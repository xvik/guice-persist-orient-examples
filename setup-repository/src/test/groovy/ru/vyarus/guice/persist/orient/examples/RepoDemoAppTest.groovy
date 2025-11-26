package ru.vyarus.guice.persist.orient.examples

import com.orientechnologies.orient.core.config.OGlobalConfiguration
import spock.lang.Specification


/**
 * @author Vyacheslav Rusakov
 * @since 02.11.2017
 */
class RepoDemoAppTest extends Specification {

    def "Check app correct"() {

        when: "running sample"
        OGlobalConfiguration.SCRIPT_POLYGLOT_USE_GRAAL.setValue(false)
        RepoDemoApp.main()

        then: "no exception"
        true
    }
}