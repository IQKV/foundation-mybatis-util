package com.iqkv.foundation.mybatis.util;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;

/**
 * MyBatis type handler for {@link UUID} &harr; SQL {@code uuid} / {@code varchar} columns.
 */
@MappedTypes(UUID.class)
public class UuidTypeHandler extends BaseTypeHandler<UUID> {

  @Override
  public void setNonNullParameter(final PreparedStatement ps, final int i,
                                  final UUID parameter, final JdbcType jdbcType) throws SQLException {
    ps.setObject(i, parameter);
  }

  @Override
  public UUID getNullableResult(final ResultSet rs, final String columnName) throws SQLException {
    final String value = rs.getString(columnName);
    return value == null ? null : UUID.fromString(value);
  }

  @Override
  public UUID getNullableResult(final ResultSet rs, final int columnIndex) throws SQLException {
    final String value = rs.getString(columnIndex);
    return value == null ? null : UUID.fromString(value);
  }

  @Override
  public UUID getNullableResult(final CallableStatement cs, final int columnIndex) throws SQLException {
    final String value = cs.getString(columnIndex);
    return value == null ? null : UUID.fromString(value);
  }
}
