/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

plugins {
	id("pulsar-client-reactive.codestyle-conventions")
	id("pulsar-client-reactive.library-conventions")
	id("pulsar-client-reactive.test-conventions")
}

dependencies {
	api(project(":pulsar-client-reactive-api"))
	api(libs.pulsar.client.api)
	api(libs.reactor.core)
	api(libs.slf4j.api)
	implementation(libs.pulsar.client.original)
	// the unshaded client does not include message encryption
	runtimeOnly(libs.pulsar.client.messagecrypto.bc)

	testImplementation(libs.junit.jupiter)
	testImplementation(libs.reactor.test)
	testImplementation(libs.assertj.core)
	testImplementation(libs.bundles.log4j)
	testImplementation(libs.mockito.core)

	"intTestImplementation"(libs.pulsar.client.admin.original)
	"intTestImplementation"(project(":pulsar-client-reactive-producer-cache-caffeine"))
	"intTestImplementation"(project(":pulsar-client-reactive-producer-cache-caffeine-shaded", configuration = "shadow"))
	"intTestImplementation"(libs.junit.jupiter)
	"intTestImplementation"(libs.testcontainers.pulsar)
	"intTestImplementation"(libs.assertj.core)
	"intTestImplementation"(libs.bundles.log4j)
}

description = "Reactive Streams adapter for Apache Pulsar Java client"
