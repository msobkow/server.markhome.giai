
// Description: Java 25 in-memory RAM DbIO implementation for SecTentRoleMemb.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.secure.secureram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import server.markhome.giai.v1_1.busmodel.busmodel.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	SecureRamSecTentRoleMembTable in-memory RAM DbIO implementation
 *	for SecTentRoleMemb.
 */
public class SecureRamSecTentRoleMembTable
	implements ISecureSecTentRoleMembTable
{
	private ISecureSchema schema;
	private Map< ISecureSecTentRoleMembPKey,
				SecureBuffSecTentRoleMemb > dictByPKey
		= new HashMap< ISecureSecTentRoleMembPKey,
				SecureBuffSecTentRoleMemb >();
	private Map< SecureBuffSecTentRoleMembByTentRoleIdxKey,
				Map< SecureBuffSecTentRoleMembPKey,
					SecureBuffSecTentRoleMemb >> dictByTentRoleIdx
		= new HashMap< SecureBuffSecTentRoleMembByTentRoleIdxKey,
				Map< SecureBuffSecTentRoleMembPKey,
					SecureBuffSecTentRoleMemb >>();
	private Map< SecureBuffSecTentRoleMembByUserIdxKey,
				Map< SecureBuffSecTentRoleMembPKey,
					SecureBuffSecTentRoleMemb >> dictByUserIdx
		= new HashMap< SecureBuffSecTentRoleMembByUserIdxKey,
				Map< SecureBuffSecTentRoleMembPKey,
					SecureBuffSecTentRoleMemb >>();

	public SecureRamSecTentRoleMembTable( ISecureSchema argSchema ) {
		schema = argSchema;
	}

	public SecureBuffSecTentRoleMemb ensureRec(ISecureSecTentRoleMemb rec) {
		return (((SecureBuffSecTentRoleMembFactoryService)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb())).ensureRec(rec));
	}

	@Override
	public ISecureSecTentRoleMemb createSecTentRoleMemb( ISecureAuthorization Authorization,
		ISecureSecTentRoleMemb iBuff )
	{
		final String S_ProcName = "createSecTentRoleMemb";
		
		SecureBuffSecTentRoleMemb Buff = (SecureBuffSecTentRoleMemb)ensureRec(iBuff);
		SecureBuffSecTentRoleMembPKey pkey = (SecureBuffSecTentRoleMembPKey)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newPKey());
		pkey.setRequiredSecTentRoleId(Buff.getRequiredSecTentRoleId());
		pkey.setRequiredLoginId(Buff.getRequiredLoginId());
		pkey.setRequiredSecTentRoleId( Buff.getRequiredSecTentRoleId() );
		pkey.setRequiredLoginId( Buff.getRequiredLoginId() );
		Buff.setRequiredContainerRole( pkey.getRequiredSecTentRoleId() );
		Buff.setRequiredParentUser( pkey.getRequiredLoginId() );
		Buff.setRequiredSecTentRoleId( pkey.getRequiredSecTentRoleId() );
		Buff.setRequiredLoginId( pkey.getRequiredLoginId() );
		SecureBuffSecTentRoleMembByTentRoleIdxKey keyTentRoleIdx = (SecureBuffSecTentRoleMembByTentRoleIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByTentRoleIdxKey();
		keyTentRoleIdx.setRequiredSecTentRoleId( Buff.getRequiredSecTentRoleId() );

		SecureBuffSecTentRoleMembByUserIdxKey keyUserIdx = (SecureBuffSecTentRoleMembByUserIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByUserIdxKey();
		keyUserIdx.setRequiredLoginId( Buff.getRequiredLoginId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSecTentRole().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSecTentRoleId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SecTentRoleMembRole",
						"SecTentRoleMembRole",
						"SecTentRole",
						"SecTentRole",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb > subdictTentRoleIdx;
		if( dictByTentRoleIdx.containsKey( keyTentRoleIdx ) ) {
			subdictTentRoleIdx = dictByTentRoleIdx.get( keyTentRoleIdx );
		}
		else {
			subdictTentRoleIdx = new HashMap< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb >();
			dictByTentRoleIdx.put( keyTentRoleIdx, subdictTentRoleIdx );
		}
		subdictTentRoleIdx.put( pkey, Buff );

		Map< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb > subdictUserIdx;
		if( dictByUserIdx.containsKey( keyUserIdx ) ) {
			subdictUserIdx = dictByUserIdx.get( keyUserIdx );
		}
		else {
			subdictUserIdx = new HashMap< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb >();
			dictByUserIdx.put( keyUserIdx, subdictUserIdx );
		}
		subdictUserIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == ISecureSecTentRoleMemb.CLASS_CODE) {
				SecureBuffSecTentRoleMemb retbuff = ((SecureBuffSecTentRoleMemb)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public ISecureSecTentRoleMemb readDerived( ISecureAuthorization Authorization,
		ICFKeyHash256 SecTentRoleId,
		String LoginId )
	{
		{	$implCommaIJavaOptAtomType$ testSecTentRoleId = SecTentRoleId;
			if (testSecTentRoleId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testLoginId = LoginId;
			if (testLoginId == null) {
				return( null );
			}
		}
		SecureBuffSecTentRoleMembPKey key = (SecureBuffSecTentRoleMembPKey)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newPKey());
		key.setRequiredSecTentRoleId( SecTentRoleId );
		key.setRequiredLoginId( LoginId );
		return( readDerived( Authorization, key ) );
	}

	public ISecureSecTentRoleMemb readDerived( ISecureAuthorization Authorization,
		ISecureSecTentRoleMembPKey PKey )
	{
		final String S_ProcName = "SecureRamSecTentRoleMemb.readDerived";
		SecureBuffSecTentRoleMembPKey key = (SecureBuffSecTentRoleMembPKey)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newPKey());
		key.setRequiredSecTentRoleId( PKey.getRequiredSecTentRoleId() );
		key.setRequiredLoginId( PKey.getRequiredLoginId() );
		ISecureSecTentRoleMemb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRoleMemb lockDerived( ISecureAuthorization Authorization,
		ISecureSecTentRoleMembPKey PKey )
	{
		final String S_ProcName = "SecureRamSecTentRoleMemb.lockDerived";
		SecureBuffSecTentRoleMembPKey key = (SecureBuffSecTentRoleMembPKey)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newPKey());
		key.setRequiredSecTentRoleId( PKey.getRequiredSecTentRoleId() );
		key.setRequiredLoginId( PKey.getRequiredLoginId() );
		ISecureSecTentRoleMemb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRoleMemb[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "SecureRamSecTentRoleMemb.readAllDerived";
		ISecureSecTentRoleMemb[] retList = new ISecureSecTentRoleMemb[ dictByPKey.values().size() ];
		Iterator< SecureBuffSecTentRoleMemb > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public ISecureSecTentRoleMemb[] readDerivedByTentRoleIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecTentRoleId )
	{
		final String S_ProcName = "SecureRamSecTentRoleMemb.readDerivedByTentRoleIdx";
		SecureBuffSecTentRoleMembByTentRoleIdxKey key = (SecureBuffSecTentRoleMembByTentRoleIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByTentRoleIdxKey();

		key.setRequiredSecTentRoleId( SecTentRoleId );
		ISecureSecTentRoleMemb[] recArray;
		if( dictByTentRoleIdx.containsKey( key ) ) {
			Map< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb > subdictTentRoleIdx
				= dictByTentRoleIdx.get( key );
			recArray = new ISecureSecTentRoleMemb[ subdictTentRoleIdx.size() ];
			Iterator< SecureBuffSecTentRoleMemb > iter = subdictTentRoleIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb > subdictTentRoleIdx
				= new HashMap< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb >();
			dictByTentRoleIdx.put( key, subdictTentRoleIdx );
			recArray = new ISecureSecTentRoleMemb[0];
		}
		return( recArray );
	}

	@Override
	public ISecureSecTentRoleMemb[] readDerivedByUserIdx( ISecureAuthorization Authorization,
		String LoginId )
	{
		final String S_ProcName = "SecureRamSecTentRoleMemb.readDerivedByUserIdx";
		SecureBuffSecTentRoleMembByUserIdxKey key = (SecureBuffSecTentRoleMembByUserIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByUserIdxKey();

		key.setRequiredLoginId( LoginId );
		ISecureSecTentRoleMemb[] recArray;
		if( dictByUserIdx.containsKey( key ) ) {
			Map< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb > subdictUserIdx
				= dictByUserIdx.get( key );
			recArray = new ISecureSecTentRoleMemb[ subdictUserIdx.size() ];
			Iterator< SecureBuffSecTentRoleMemb > iter = subdictUserIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb > subdictUserIdx
				= new HashMap< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb >();
			dictByUserIdx.put( key, subdictUserIdx );
			recArray = new ISecureSecTentRoleMemb[0];
		}
		return( recArray );
	}

	@Override
	public ISecureSecTentRoleMemb readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecTentRoleId,
		String LoginId )
	{
		final String S_ProcName = "SecureRamSecTentRoleMemb.readDerivedByIdIdx() ";
		SecureBuffSecTentRoleMembPKey key = (SecureBuffSecTentRoleMembPKey)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newPKey());
		key.setRequiredSecTentRoleId( SecTentRoleId );
		key.setRequiredLoginId( LoginId );
		ISecureSecTentRoleMemb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRoleMemb readRec( ISecureAuthorization Authorization,
		ICFKeyHash256 SecTentRoleId,
		String LoginId )
	{
		SecureBuffSecTentRoleMembPKey key = (SecureBuffSecTentRoleMembPKey)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newPKey());
		key.setRequiredSecTentRoleId( SecTentRoleId );
		key.setRequiredLoginId( LoginId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public ISecureSecTentRoleMemb readRec( ISecureAuthorization Authorization,
		ISecureSecTentRoleMembPKey PKey )
	{
		final String S_ProcName = "SecureRamSecTentRoleMemb.readRec";
		ISecureSecTentRoleMemb buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSecTentRoleMemb.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRoleMemb lockRec( ISecureAuthorization Authorization,
		ISecureSecTentRoleMembPKey PKey )
	{
		final String S_ProcName = "lockRec";
		ISecureSecTentRoleMemb buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSecTentRoleMemb.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecTentRoleMemb[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "SecureRamSecTentRoleMemb.readAllRec";
		ISecureSecTentRoleMemb buff;
		ArrayList<ISecureSecTentRoleMemb> filteredList = new ArrayList<ISecureSecTentRoleMemb>();
		ISecureSecTentRoleMemb[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecTentRoleMemb.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new ISecureSecTentRoleMemb[0] ) );
	}

	@Override
	public ISecureSecTentRoleMemb readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecTentRoleId,
		String LoginId )
	{
		final String S_ProcName = "SecureRamSecTentRoleMemb.readRecByIdIdx() ";
		ISecureSecTentRoleMemb buff = readDerivedByIdIdx( Authorization,
			SecTentRoleId,
			LoginId );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureSecTentRoleMemb.CLASS_CODE ) ) {
			return( (ISecureSecTentRoleMemb)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureSecTentRoleMemb[] readRecByTentRoleIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecTentRoleId )
	{
		final String S_ProcName = "SecureRamSecTentRoleMemb.readRecByTentRoleIdx() ";
		ISecureSecTentRoleMemb buff;
		ArrayList<ISecureSecTentRoleMemb> filteredList = new ArrayList<ISecureSecTentRoleMemb>();
		ISecureSecTentRoleMemb[] buffList = readDerivedByTentRoleIdx( Authorization,
			SecTentRoleId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecTentRoleMemb.CLASS_CODE ) ) {
				filteredList.add( (ISecureSecTentRoleMemb)buff );
			}
		}
		return( filteredList.toArray( new ISecureSecTentRoleMemb[0] ) );
	}

	@Override
	public ISecureSecTentRoleMemb[] readRecByUserIdx( ISecureAuthorization Authorization,
		String LoginId )
	{
		final String S_ProcName = "SecureRamSecTentRoleMemb.readRecByUserIdx() ";
		ISecureSecTentRoleMemb buff;
		ArrayList<ISecureSecTentRoleMemb> filteredList = new ArrayList<ISecureSecTentRoleMemb>();
		ISecureSecTentRoleMemb[] buffList = readDerivedByUserIdx( Authorization,
			LoginId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecTentRoleMemb.CLASS_CODE ) ) {
				filteredList.add( (ISecureSecTentRoleMemb)buff );
			}
		}
		return( filteredList.toArray( new ISecureSecTentRoleMemb[0] ) );
	}

	@Override
	public ISecureSecTentRoleMemb updateSecTentRoleMemb( ISecureAuthorization Authorization,
		ISecureSecTentRoleMemb iBuff )
	{
		SecureBuffSecTentRoleMemb Buff = (SecureBuffSecTentRoleMemb)ensureRec(iBuff);
		SecureBuffSecTentRoleMembPKey pkey = (SecureBuffSecTentRoleMembPKey)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newPKey());
		pkey = (SecureBuffSecTentRoleMembPKey)Buff.getPKey();
		SecureBuffSecTentRoleMemb existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecTentRoleMemb",
				"Existing record not found",
				"Existing record not found",
				"SecTentRoleMemb",
				"SecTentRoleMemb",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecTentRoleMemb",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		SecureBuffSecTentRoleMembByTentRoleIdxKey existingKeyTentRoleIdx = (SecureBuffSecTentRoleMembByTentRoleIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByTentRoleIdxKey();
		existingKeyTentRoleIdx.setRequiredSecTentRoleId( existing.getRequiredSecTentRoleId() );

		SecureBuffSecTentRoleMembByTentRoleIdxKey newKeyTentRoleIdx = (SecureBuffSecTentRoleMembByTentRoleIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByTentRoleIdxKey();
		newKeyTentRoleIdx.setRequiredSecTentRoleId( Buff.getRequiredSecTentRoleId() );

		SecureBuffSecTentRoleMembByUserIdxKey existingKeyUserIdx = (SecureBuffSecTentRoleMembByUserIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByUserIdxKey();
		existingKeyUserIdx.setRequiredLoginId( existing.getRequiredLoginId() );

		SecureBuffSecTentRoleMembByUserIdxKey newKeyUserIdx = (SecureBuffSecTentRoleMembByUserIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByUserIdxKey();
		newKeyUserIdx.setRequiredLoginId( Buff.getRequiredLoginId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSecTentRole().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSecTentRoleId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecTentRoleMemb",
						"Container",
						"Container",
						"SecTentRoleMembRole",
						"SecTentRoleMembRole",
						"SecTentRole",
						"SecTentRole",
						null );
				}
			}
		}

		// Update is valid

		Map< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTentRoleIdx.get( existingKeyTentRoleIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTentRoleIdx.containsKey( newKeyTentRoleIdx ) ) {
			subdict = dictByTentRoleIdx.get( newKeyTentRoleIdx );
		}
		else {
			subdict = new HashMap< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb >();
			dictByTentRoleIdx.put( newKeyTentRoleIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByUserIdx.get( existingKeyUserIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByUserIdx.containsKey( newKeyUserIdx ) ) {
			subdict = dictByUserIdx.get( newKeyUserIdx );
		}
		else {
			subdict = new HashMap< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb >();
			dictByUserIdx.put( newKeyUserIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecTentRoleMemb( ISecureAuthorization Authorization,
		ISecureSecTentRoleMemb iBuff )
	{
		final String S_ProcName = "SecureRamSecTentRoleMembTable.deleteSecTentRoleMemb() ";
		SecureBuffSecTentRoleMemb Buff = (SecureBuffSecTentRoleMemb)ensureRec(iBuff);
		int classCode;
		SecureBuffSecTentRoleMembPKey pkey = (SecureBuffSecTentRoleMembPKey)(Buff.getPKey());
		SecureBuffSecTentRoleMemb existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecTentRoleMemb",
				pkey );
		}
		SecureBuffSecTentRoleMembByTentRoleIdxKey keyTentRoleIdx = (SecureBuffSecTentRoleMembByTentRoleIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByTentRoleIdxKey();
		keyTentRoleIdx.setRequiredSecTentRoleId( existing.getRequiredSecTentRoleId() );

		SecureBuffSecTentRoleMembByUserIdxKey keyUserIdx = (SecureBuffSecTentRoleMembByUserIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByUserIdxKey();
		keyUserIdx.setRequiredLoginId( existing.getRequiredLoginId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< SecureBuffSecTentRoleMembPKey, SecureBuffSecTentRoleMemb > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTentRoleIdx.get( keyTentRoleIdx );
		subdict.remove( pkey );

		subdict = dictByUserIdx.get( keyUserIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteSecTentRoleMembByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecTentRoleId,
		String LoginId )
	{
		SecureBuffSecTentRoleMembPKey key = (SecureBuffSecTentRoleMembPKey)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newPKey());
		key.setRequiredSecTentRoleId( SecTentRoleId );
		key.setRequiredLoginId( LoginId );
		deleteSecTentRoleMembByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecTentRoleMembByIdIdx( ISecureAuthorization Authorization,
		ISecureSecTentRoleMembPKey PKey )
	{
		SecureBuffSecTentRoleMembPKey key = (SecureBuffSecTentRoleMembPKey)(schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newPKey());
		key.setRequiredSecTentRoleId( PKey.getRequiredSecTentRoleId() );
		key.setRequiredLoginId( PKey.getRequiredLoginId() );
		SecureBuffSecTentRoleMembPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		SecureBuffSecTentRoleMemb cur;
		LinkedList<SecureBuffSecTentRoleMemb> matchSet = new LinkedList<SecureBuffSecTentRoleMemb>();
		Iterator<SecureBuffSecTentRoleMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecTentRoleMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecTentRoleMemb)(schema.getTableSecTentRoleMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecTentRoleId(),
				cur.getRequiredLoginId() ));
			deleteSecTentRoleMemb( Authorization, cur );
		}
	}

	@Override
	public void deleteSecTentRoleMembByTentRoleIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 argSecTentRoleId )
	{
		SecureBuffSecTentRoleMembByTentRoleIdxKey key = (SecureBuffSecTentRoleMembByTentRoleIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByTentRoleIdxKey();
		key.setRequiredSecTentRoleId( argSecTentRoleId );
		deleteSecTentRoleMembByTentRoleIdx( Authorization, key );
	}

	@Override
	public void deleteSecTentRoleMembByTentRoleIdx( ISecureAuthorization Authorization,
		ISecureSecTentRoleMembByTentRoleIdxKey argKey )
	{
		SecureBuffSecTentRoleMemb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSecTentRoleMemb> matchSet = new LinkedList<SecureBuffSecTentRoleMemb>();
		Iterator<SecureBuffSecTentRoleMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecTentRoleMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecTentRoleMemb)(schema.getTableSecTentRoleMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecTentRoleId(),
				cur.getRequiredLoginId() ));
			deleteSecTentRoleMemb( Authorization, cur );
		}
	}

	@Override
	public void deleteSecTentRoleMembByUserIdx( ISecureAuthorization Authorization,
		String argLoginId )
	{
		SecureBuffSecTentRoleMembByUserIdxKey key = (SecureBuffSecTentRoleMembByUserIdxKey)schema.getSecureBuffFactory().getFactorySecTentRoleMemb().newByUserIdxKey();
		key.setRequiredLoginId( argLoginId );
		deleteSecTentRoleMembByUserIdx( Authorization, key );
	}

	@Override
	public void deleteSecTentRoleMembByUserIdx( ISecureAuthorization Authorization,
		ISecureSecTentRoleMembByUserIdxKey argKey )
	{
		SecureBuffSecTentRoleMemb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSecTentRoleMemb> matchSet = new LinkedList<SecureBuffSecTentRoleMemb>();
		Iterator<SecureBuffSecTentRoleMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecTentRoleMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecTentRoleMemb)(schema.getTableSecTentRoleMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecTentRoleId(),
				cur.getRequiredLoginId() ));
			deleteSecTentRoleMemb( Authorization, cur );
		}
	}
}
