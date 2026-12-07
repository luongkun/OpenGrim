__int64 *__fastcall sub_46EF35C1B440(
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
      v33 = &unk_46EF43E2EDFF;
      a5 = &unk_46EF43E36C42;
      a6 = sub_46EF3E54B1C0;
      a7 = &unk_46EF43E2E58F;
      a8 = &unk_46EF43E36C42;
      a9 = sub_46EF3E54B350;
      a10 = &unk_46EF43E2F342;
      a11 = &unk_46EF43E36C51;
      a12 = sub_46EF3E54B4E0;
      a13 = &unk_46EF43E2EF48;
      a14 = &unk_46EF43E2EF60;
      a15 = sub_46EF3E54B760;
      a16 = &unk_46EF43E2EF75;
      a17 = &unk_46EF43E2E713;
      a18 = sub_46EF3E54C260;
      a19 = &unk_46EF43E2EF7E;
      a20 = &unk_46EF43E2EF90;
      a21 = sub_46EF3E54CDE0;
      a22 = &unk_46EF43E36C5B;
      a23 = &unk_46EF43E36C5E;
      a24 = sub_46EF3E54D9B0;
      a25 = &unk_46EF43E36C67;
      a26 = &unk_46EF43E36C6A;
      a27 = sub_46EF3E54DAB0;
      a28 = &unk_46EF43E36C73;
      a29 = &unk_46EF43E2EFBE;
      a30 = sub_46EF3E54DBB0;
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
