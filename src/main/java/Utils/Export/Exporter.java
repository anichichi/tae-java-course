package Utils.Export;

import Data.Data;
import Data.UserStatistics;

import java.util.List;

public interface Exporter {

    void export(List<Data.User> users, UserStatistics stats, String filepath) throws Exception;

    String getExtension();

    String getFormatName();
}