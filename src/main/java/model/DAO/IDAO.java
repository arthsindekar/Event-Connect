package model.DAO;

import java.util.List;

import model.User;

public interface IDAO <T> {
  void save(T t) throws Exception;

  void update(T t) throws Exception;

  void delete(T t) throws Exception;


}
