/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.utils;

import inet.ipaddr.AddressStringException;
import inet.ipaddr.IPAddress;
import inet.ipaddr.IPAddressString;
import inet.ipaddr.IPAddressStringParameters;
import inet.ipaddr.ipv4.IPv4Address;
import inet.ipaddr.ipv6.IPv6Address;
import lombok.experimental.UtilityClass;
import org.opensearch.sql.exception.SemanticCheckException;

@UtilityClass
public class IPUtils {

    // Parameters for IP address strings.
    private static final IPAddressStringParameters.Builder commonValidationOptions = new IPAddressStringParameters.Builder().allowEmpty(false).allowMask(false).setEmptyAsLoopback(false).allowPrefixOnly(false).allow_inet_aton(false).allowSingleSegment(false);

    private static final IPAddressStringParameters ipAddressStringParameters = commonValidationOptions.allowPrefix(false).toParams();

    private static final IPAddressStringParameters ipAddressRangeStringParameters = commonValidationOptions.allowPrefix(true).toParams();

    /**
     * Builds and returns the {@link IPAddress} represented by the given IP address range string in
     * CIDR (classless inter-domain routing) notation. Throws {@link SemanticCheckException} if it
     * does not represent a valid IP address range. Supports both IPv4 and IPv6 address ranges.
     */
    public static IPAddress toRange(String s) throws SemanticCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds and returns the {@link IPAddress} represented to the given IP address string. Throws
     * {@link SemanticCheckException} if it does not represent a valid IP address. Supports both IPv4
     * and IPv6 addresses.
     */
    public static IPAddress toAddress(String s) throws SemanticCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compares the given {@link IPAddress} objects for order. Returns a negative integer, zero, or a
     * positive integer if the first {@link IPAddress} object is less than, equal to, or greater than
     * the second one. IPv4 addresses are mapped to IPv6 for comparison.
     */
    public static int compare(IPAddress a, IPAddress b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link IPv6Address} corresponding to the given {@link IPAddress}.
     */
    private static IPv6Address toIPv6Address(IPAddress ipAddress) {
        return ipAddress instanceof IPv4Address iPv4Address ? iPv4Address.toIPv6() : (IPv6Address) ipAddress;
    }
}
