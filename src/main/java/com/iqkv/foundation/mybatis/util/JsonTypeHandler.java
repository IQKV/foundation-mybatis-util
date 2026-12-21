package com.iqkv.foundation.mybatis.util;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.postgresql.util.PGobject;

/**
 * MyBatis type handler for a raw JSON {@link String} &harr; PostgreSQL {@code jsonb} column.
 *
 * <p>Requires the PostgreSQL JDBC driver on the classpath.
 */
public class JsonTypeHandler extends BaseTypeHandler<String> {

  @Override
  public void setNonNullParameter(final PreparedStatement ps, final int i, final String parameter,
                                  final JdbcType jdbcType) throws SQLException {
    final PGobject jsonObject = new PGobject();
    jsonObject.setType("jsonb");
    jsonObject.setValue(parameter);
    ps.setObject(i, jsonObject);
  }

  @Override
  public String getNullableResult(final ResultSet rs, final String columnName) throws SQLException {
    return rs.getString(columnName);
  }

  @Override
  public String getNullableResult(final ResultSet rs, final int columnIndex) throws SQLException {
    return rs.getString(columnIndex);
  }

  @Override
  public String getNullableResult(final CallableStatement cs, final int columnIndex) throws SQLException {
    return cs.getString(columnIndex);
  }
}
