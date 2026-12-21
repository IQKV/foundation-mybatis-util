package com.iqkv.foundation.mybatis.util;

import java.sql.Array;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;

/**
 * MyBatis type handler that maps a PostgreSQL {@code text[]} array column
 * (e.g. produced by {@code array_agg}) to a Java {@code List<String>}.
 *
 * <p>Requires the PostgreSQL JDBC driver on the classpath.
 */
@MappedTypes(List.class)
public class StringArrayTypeHandler extends BaseTypeHandler<List<String>> {

  @Override
  public void setNonNullParameter(final PreparedStatement ps, final int i,
                                  final List<String> parameter,
                                  final JdbcType jdbcType) throws SQLException {
    final Array array = ps.getConnection().createArrayOf("text", parameter.toArray());
    ps.setArray(i, array);
  }

  @Override
  public List<String> getNullableResult(final ResultSet rs,
                                        final String columnName) throws SQLException {
    return StringArrayTypeHandler.toList(rs.getArray(columnName));
  }

  @Override
  public List<String> getNullableResult(final ResultSet rs,
                                        final int columnIndex) throws SQLException {
    return StringArrayTypeHandler.toList(rs.getArray(columnIndex));
  }

  @Override
  public List<String> getNullableResult(final CallableStatement cs,
                                        final int columnIndex) throws SQLException {
    return StringArrayTypeHandler.toList(cs.getArray(columnIndex));
  }

  private static List<String> toList(final Array sqlArray) throws SQLException {
    if (sqlArray == null) {
      return Collections.emptyList();
    }
    final String[] arr = (String[]) sqlArray.getArray();
    return arr == null ? Collections.emptyList() : Arrays.asList(arr);
  }
}
