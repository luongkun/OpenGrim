__int64 *__fastcall sub_46EF35C875E0(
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
        __int64 (__fastcall *a30)())
{
  __int64 *result; // rax
  __int64 v31; // rdx
  __int64 v32; // rsi
  void *v33; // [rsp+128h] [rbp+20h] BYREF

  result = a2;
  v31 = *a3;
  if ( *a3 != 0 )
  {
    v32 = *result;
    if ( *result != 0 )
    {
      v33 = &unk_46EF43E2EF48;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF3BEEAB80;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF3BEEB810;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF3BEEC4E0;
      a13 = &unk_46EF43E442E2;
      a14 = &unk_46EF43E2E713;
      a15 = sub_46EF3BEED260;
      a16 = &unk_46EF43E442E5;
      a17 = &unk_46EF43E2E713;
      a18 = sub_46EF3BEED360;
      a19 = &unk_46EF43E442E8;
      a20 = &unk_46EF43E2E713;
      a21 = sub_46EF3BEED460;
      a22 = &unk_46EF43E442EB;
      a23 = &unk_46EF43E2E713;
      a24 = sub_46EF3BEED560;
      a25 = &unk_46EF43E442EE;
      a26 = &unk_46EF43E2E713;
      a27 = sub_46EF3BEED660;
      a28 = &unk_46EF43E442F1;
      a29 = &unk_46EF43E2E713;
      a30 = sub_46EF3BEED760;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v32 + 1720LL))(
                            v32,
                            v31,
                            &v33,
                            9);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v32 + 1824LL))(v32);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v32 + 128LL))(v32);
      }
    }
  }
  return result;
}
