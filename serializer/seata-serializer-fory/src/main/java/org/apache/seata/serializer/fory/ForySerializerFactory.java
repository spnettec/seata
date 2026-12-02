/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.seata.serializer.fory;

import org.apache.fory.Fory;
import org.apache.fory.ThreadSafeFory;
import org.apache.fory.config.CompatibleMode;
import org.apache.seata.core.serializer.SerializerSecurityRegistry;

public class ForySerializerFactory {
    private static final ForySerializerFactory FACTORY = new ForySerializerFactory();

    private static final ThreadSafeFory FORY = Fory.builder()
            .withXlang(false)
            .requireClassRegistration(false)
            .withRefTracking(true)
            .withCompatibleMode(CompatibleMode.COMPATIBLE)
            .withTypeChecker((resolver, className) ->
                    SerializerSecurityRegistry.getAllowClassPattern().contains(className))
            .buildThreadLocalFory();

    public static ForySerializerFactory getInstance() {
        return FACTORY;
    }

    public ThreadSafeFory get() {
        return FORY;
    }
}
