__int64 *__fastcall sub_46EF35CBB2A0(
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
        void *a18,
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
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+2D8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2F340;
      a5 = &unk_46EF43E323B9;
      a6 = sub_46EF42B57280;
      a7 = &unk_46EF43E2E978;
      a8 = &unk_46EF43E3E562;
      a9 = sub_46EF42B631C0;
      a10 = &unk_46EF43E2E58B;
      a11 = &unk_46EF43E41364;
      a12 = sub_46EF42B6A350;
      a13 = &unk_46EF43E2E81E;
      a14 = &unk_46EF43E2E210;
      a15 = sub_46EF42B8D9E0;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E2E229;
      a18 = &unk_46EF42B92F10;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2EC80;
      a21 = sub_46EF42B92F20;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2ECA0;
      a24 = sub_46EF42B936B0;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2ECC0;
      a27 = sub_46EF42B953B0;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2ECF0;
      a30 = sub_46EF42B954B0;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E2E4C0;
      a33 = sub_46EF42B95FF0;
      a34 = &unk_46EF43E2E242;
      a35 = &unk_46EF43E2E591;
      a36 = sub_46EF42B971A0;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E597;
      a39 = sub_46EF42B99480;
      a40 = &unk_46EF43E2E242;
      a41 = &unk_46EF43E2E5A0;
      a42 = sub_46EF42B99550;
      a43 = &unk_46EF43E2E242;
      a44 = &unk_46EF43E2E4C0;
      a45 = sub_46EF42B9A150;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E238;
      a48 = sub_46EF42B9B3C0;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E23E;
      a51 = sub_46EF42B9C280;
      a52 = &unk_46EF43E2E242;
      a53 = &unk_46EF43E2E250;
      a54 = sub_46EF42BA4F20;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E270;
      a57 = sub_46EF42BA5700;
      a58 = &unk_46EF43E2E242;
      a59 = &unk_46EF43E2E270;
      a60 = sub_46EF42BA5B80;
      a61 = &unk_46EF43E2E2C0;
      a62 = &unk_46EF43E2E2D0;
      a63 = sub_46EF42BA5F60;
      a64 = &unk_46EF43E2E227;
      STACK[0x4C0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x4C8] = (unsigned __int64)sub_46EF42BA7F40;
      STACK[0x4D0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x4D8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x4E0] = (unsigned __int64)sub_46EF42BA86C0;
      STACK[0x4E8] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x4F0] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x4F8] = (unsigned __int64)sub_46EF42BA8B20;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x508] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x510] = (unsigned __int64)sub_46EF42BAC040;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x528] = (unsigned __int64)sub_46EF42BADE60;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x540] = (unsigned __int64)sub_46EF42BAE4E0;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E48FA0;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x558] = (unsigned __int64)sub_46EF42BAF690;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            27);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
