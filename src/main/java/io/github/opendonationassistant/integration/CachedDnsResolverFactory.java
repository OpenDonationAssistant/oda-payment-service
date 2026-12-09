package io.github.opendonationassistant.integration;

import io.micronaut.context.annotation.Factory;
import io.netty.channel.socket.nio.NioDatagramChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.resolver.AddressResolverGroup;
import io.netty.resolver.dns.DnsAddressResolverGroup;
import io.netty.resolver.dns.DnsNameResolverBuilder;
import jakarta.inject.Named;
import jakarta.inject.Singleton;

@Factory
public class CachedDnsResolverFactory {

  @Singleton
  @Named("cached-dns")
  public AddressResolverGroup<?> cachedDnsResolverGroup() {
    return new DnsAddressResolverGroup(
      new DnsNameResolverBuilder()
        .channelType(NioDatagramChannel.class)
        .socketChannelType(NioSocketChannel.class)
        .ttl(60, 600)
        .negativeTtl(0)
    );
  }
}
