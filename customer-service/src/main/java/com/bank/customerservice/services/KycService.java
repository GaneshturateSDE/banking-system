package com.bank.customerservice.services;

import com.bank.customerservice.dto.KycDetailRequest;
import com.bank.customerservice.dto.KycDetailResponse;
import com.bank.customerservice.entitys.Customer;
import com.bank.customerservice.entitys.KycDetail;
import com.bank.customerservice.enums.KycStatus;
import com.bank.customerservice.exceptions.ResourceNotFoundException;
import com.bank.customerservice.repository.CustomerRepository;
import com.bank.customerservice.repository.KycRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KycService {

    private  final KycRepository kycRepository;
    private  final CustomerRepository customerRepository;


    public KycDetailResponse submitKycDetails(Long customerId, KycDetailRequest request){
        Customer customer=customerRepository.findById(customerId).orElseThrow(()->new ResourceNotFoundException("customer not found"));
        KycDetail kycDetail=KycDetail.builder().status(KycStatus.PENDING)
                .aadharNumber(request.getAadharNumber())
                .panNumber(request.getPanNumber())
                .customer(customer)
                .build();

         KycDetail newKycDetail= kycRepository.save(kycDetail);
         return maptoResponse(newKycDetail);
    }

    public KycDetailResponse getKycDetailByCustomerId(Long customerId){
          KycDetail kycDetail=kycRepository.findByCustomerId(customerId)
                  .orElseThrow(()-> new ResourceNotFoundException("Kyc details not found"));

         return maptoResponse(kycDetail);
    }

    public  KycDetailResponse updateKyc(Long customerId,KycDetailRequest request){
        KycDetail kycDetail=kycRepository.findByCustomerId(customerId)
                .orElseThrow(()-> new ResourceNotFoundException("Kyc details not found"));
               kycDetail.setAadharNumber(request.getAadharNumber());
               kycDetail.setPanNumber(request.getPanNumber());
               kycDetail=kycRepository.save(kycDetail);
        return maptoResponse(kycDetail);
    }



    public KycDetailResponse approveKyc(Long kycDetailId){
        KycDetail kycDetail=kycRepository.findById(kycDetailId)
                .orElseThrow(()-> new ResourceNotFoundException("Kyc details not found"));
        kycDetail.setStatus(KycStatus.VERIFIED);
        kycRepository.save(kycDetail);
        return maptoResponse(kycDetail);
    }


    public KycDetailResponse rejectKyc(Long kycDetailId){
        KycDetail kycDetail=kycRepository.findById(kycDetailId)
                .orElseThrow(()-> new ResourceNotFoundException("Kyc details not found"));
            kycDetail.setStatus(KycStatus.REJECTED);

            kycRepository.save(kycDetail);
        return maptoResponse(kycDetail);
    }


    private KycDetailResponse maptoResponse(KycDetail kycDetail){
        return KycDetailResponse.builder()
                .id(kycDetail.getId())
                .aadharNumber(kycDetail.getAadharNumber())
                .panNumber(kycDetail.getPanNumber())
                .status(kycDetail.getStatus())
                .customer(kycDetail.getCustomer())
                .build();
    }


}
