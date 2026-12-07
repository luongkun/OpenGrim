__int64 *__fastcall sub_46EF35C82CF0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)())
{
  __int64 *result; // rax
  __int64 v37; // rdx
  __int64 v38; // rsi
  void *v39; // [rsp+158h] [rbp+20h] BYREF

  result = a2;
  v37 = *a3;
  if ( *a3 != 0 )
  {
    v38 = *result;
    if ( *result != 0 )
    {
      v39 = &unk_46EF43E2EDFF;
      a5 = &unk_46EF43E2E564;
      a6 = sub_46EF3EA6BB90;
      a7 = &unk_46EF43E2EF48;
      a8 = &unk_46EF43E2EF60;
      a9 = sub_46EF3EA6BD40;
      a10 = &unk_46EF43E2EF75;
      a11 = &unk_46EF43E2E713;
      a12 = sub_46EF3EA6CAA0;
      a13 = &unk_46EF43E2EF7E;
      a14 = &unk_46EF43E2EF90;
      a15 = sub_46EF3EA6D860;
      a16 = &unk_46EF43E43AE2;
      a17 = &unk_46EF43E3A139;
      a18 = sub_46EF3EA6E690;
      a19 = &unk_46EF43E43AE5;
      a20 = &unk_46EF43E411F2;
      a21 = sub_46EF3EA6E790;
      a22 = &unk_46EF43E43AE8;
      a23 = &unk_46EF43E43AEB;
      a24 = sub_46EF3EA6E890;
      a25 = &unk_46EF43E43AF4;
      a26 = &unk_46EF43E2E713;
      a27 = sub_46EF3EA6E990;
      a28 = &unk_46EF43E43AF7;
      a29 = &unk_46EF43E32010;
      a30 = sub_46EF3EA6EA90;
      a31 = &unk_46EF43E43AFA;
      a32 = &unk_46EF43E32010;
      a33 = sub_46EF3EA6EB90;
      a34 = &unk_46EF43E43AFD;
      a35 = &unk_46EF43E32010;
      a36 = sub_46EF3EA6EC90;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v38 + 1720LL))(
                            v38,
                            v37,
                            &v39,
                            11);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v38 + 1824LL))(v38);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v38 + 128LL))(v38);
      }
    }
  }
  return result;
}
