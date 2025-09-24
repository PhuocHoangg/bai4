package org.example.baitap4.service;



import org.example.baitap4.entity.CauThu;

import java.util.List;

public interface ICauThuService {
    List<CauThu> findAll();
    CauThu findById(int id);
    Boolean addCauThu(CauThu cauThu);
    void deleteCauThu(int id);
    void updateCauThu(CauThu cauThu);
}
