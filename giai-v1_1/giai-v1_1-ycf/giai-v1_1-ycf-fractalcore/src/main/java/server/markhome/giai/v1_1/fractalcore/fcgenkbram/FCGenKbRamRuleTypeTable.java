/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.fcgenkbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binary.Base64;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;

/*
 *	CFGenKbRamRuleTypeTable in-memory RAM DbIO implementation
 *	for RuleType.
 */
public class CFGenKbRamRuleTypeTable
	implements ICFGenKbRuleTypeTable
{
	private ICFGenKbSchema schema;
	private Map< CFGenKbRuleTypePKey,
				CFGenKbRuleTypeBuff > dictByPKey
		= new HashMap< CFGenKbRuleTypePKey,
				CFGenKbRuleTypeBuff >();
	private Map< CFGenKbRuleTypeByNameIdxKey,
			CFGenKbRuleTypeBuff > dictByNameIdx
		= new HashMap< CFGenKbRuleTypeByNameIdxKey,
			CFGenKbRuleTypeBuff >();

	public CFGenKbRamRuleTypeTable( ICFGenKbSchema argSchema ) {
		schema = argSchema;
	}

	public void createRuleType( CFGenKbAuthorization Authorization,
		CFGenKbRuleTypeBuff Buff )
	{
		final String S_ProcName = "createRuleType";
		CFGenKbRuleTypePKey pkey = schema.getFactoryRuleType().newPKey();
		pkey.setRequiredId( schema.nextRuleTypeIdGen() );
		Buff.setRequiredId( pkey.getRequiredId() );
		CFGenKbRuleTypeByNameIdxKey keyNameIdx = schema.getFactoryRuleType().newNameIdxKey();
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFLibUniqueIndexViolationException( getClass(),
				S_ProcName,
				"RuleTypeName",
				keyNameIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

	}

	public CFGenKbRuleTypeBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbRuleTypePKey PKey )
	{
		final String S_ProcName = "CFGenKbRamRuleType.readDerived";
		CFGenKbRuleTypePKey key = schema.getFactoryRuleType().newPKey();
		key.setRequiredId( PKey.getRequiredId() );
		CFGenKbRuleTypeBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleTypeBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbRuleTypePKey PKey )
	{
		final String S_ProcName = "CFGenKbRamRuleType.readDerived";
		CFGenKbRuleTypePKey key = schema.getFactoryRuleType().newPKey();
		key.setRequiredId( PKey.getRequiredId() );
		CFGenKbRuleTypeBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleTypeBuff[] readAllDerived( CFGenKbAuthorization Authorization ) {
		final String S_ProcName = "CFGenKbRamRuleType.readAllDerived";
		CFGenKbRuleTypeBuff[] retList = new CFGenKbRuleTypeBuff[ dictByPKey.values().size() ];
		Iterator< CFGenKbRuleTypeBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFGenKbRuleTypeBuff readDerivedByNameIdx( CFGenKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "CFGenKbRamRuleType.readDerivedByNameIdx";
		CFGenKbRuleTypeByNameIdxKey key = schema.getFactoryRuleType().newNameIdxKey();
		key.setRequiredName( Name );

		CFGenKbRuleTypeBuff buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleTypeBuff readDerivedByIdIdx( CFGenKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "CFGenKbRamRuleType.readDerivedByIdIdx() ";
		CFGenKbRuleTypePKey key = schema.getFactoryRuleType().newPKey();
		key.setRequiredId( Id );

		CFGenKbRuleTypeBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleTypeBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbRuleTypePKey PKey )
	{
		final String S_ProcName = "CFGenKbRamRuleType.readBuff";
		CFGenKbRuleTypeBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a926" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleTypeBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbRuleTypePKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFGenKbRuleTypeBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a926" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbRuleTypeBuff[] readAllBuff( CFGenKbAuthorization Authorization )
	{
		final String S_ProcName = "CFGenKbRamRuleType.readAllBuff";
		CFGenKbRuleTypeBuff buff;
		ArrayList<CFGenKbRuleTypeBuff> filteredList = new ArrayList<CFGenKbRuleTypeBuff>();
		CFGenKbRuleTypeBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a926" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFGenKbRuleTypeBuff[0] ) );
	}

	public CFGenKbRuleTypeBuff readBuffByIdIdx( CFGenKbAuthorization Authorization,
		short Id )
	{
		final String S_ProcName = "CFGenKbRamRuleType.readBuffByIdIdx() ";
		CFGenKbRuleTypeBuff buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && buff.getClassCode().equals( "a926" ) ) {
			return( (CFGenKbRuleTypeBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbRuleTypeBuff readBuffByNameIdx( CFGenKbAuthorization Authorization,
		String Name )
	{
		final String S_ProcName = "CFGenKbRamRuleType.readBuffByNameIdx() ";
		CFGenKbRuleTypeBuff buff = readDerivedByNameIdx( Authorization,
			Name );
		if( ( buff != null ) && buff.getClassCode().equals( "a926" ) ) {
			return( (CFGenKbRuleTypeBuff)buff );
		}
		else {
			return( null );
		}
	}

	public void updateRuleType( CFGenKbAuthorization Authorization,
		CFGenKbRuleTypeBuff Buff )
	{
		CFGenKbRuleTypePKey pkey = schema.getFactoryRuleType().newPKey();
		pkey.setRequiredId( Buff.getRequiredId() );
		CFGenKbRuleTypeBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateRuleType",
				"Existing record not found",
				"RuleType",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFLibCollisionDetectedException( getClass(),
				"updateRuleType",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		CFGenKbRuleTypeByNameIdxKey existingKeyNameIdx = schema.getFactoryRuleType().newNameIdxKey();
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		CFGenKbRuleTypeByNameIdxKey newKeyNameIdx = schema.getFactoryRuleType().newNameIdxKey();
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFLibUniqueIndexViolationException( getClass(),
					"updateRuleType",
					"RuleTypeName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< CFGenKbRuleTypePKey, CFGenKbRuleTypeBuff > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

	}

	public void deleteRuleType( CFGenKbAuthorization Authorization,
		CFGenKbRuleTypeBuff Buff )
	{
		final String S_ProcName = "CFGenKbRamRuleTypeTable.deleteRuleType() ";
		String classCode;
		CFGenKbRuleTypePKey pkey = schema.getFactoryRuleType().newPKey();
		pkey.setRequiredId( Buff.getRequiredId() );
		CFGenKbRuleTypeBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteRuleType",
				pkey );
		}
		CFGenKbRuleTypeByNameIdxKey keyNameIdx = schema.getFactoryRuleType().newNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		if( schema.getTableGenItem().readDerivedByRuleTypeIdx( Authorization,
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteRuleType",
				"Lookup",
				"RuleType",
				"GenItem",
				pkey );
		}

		// Delete is valid
		Map< CFGenKbRuleTypePKey, CFGenKbRuleTypeBuff > subdict;

		dictByPKey.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	public void deleteRuleTypeByIdIdx( CFGenKbAuthorization Authorization,
		short argId )
	{
		CFGenKbRuleTypePKey key = schema.getFactoryRuleType().newPKey();
		key.setRequiredId( argId );
		deleteRuleTypeByIdIdx( Authorization, key );
	}

	public void deleteRuleTypeByIdIdx( CFGenKbAuthorization Authorization,
		CFGenKbRuleTypePKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFGenKbRuleTypeBuff cur;
		LinkedList<CFGenKbRuleTypeBuff> matchSet = new LinkedList<CFGenKbRuleTypeBuff>();
		Iterator<CFGenKbRuleTypeBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbRuleTypeBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRuleType().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteRuleType( Authorization, cur );
		}
	}

	public void deleteRuleTypeByNameIdx( CFGenKbAuthorization Authorization,
		String argName )
	{
		CFGenKbRuleTypeByNameIdxKey key = schema.getFactoryRuleType().newNameIdxKey();
		key.setRequiredName( argName );
		deleteRuleTypeByNameIdx( Authorization, key );
	}

	public void deleteRuleTypeByNameIdx( CFGenKbAuthorization Authorization,
		CFGenKbRuleTypeByNameIdxKey argKey )
	{
		CFGenKbRuleTypeBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbRuleTypeBuff> matchSet = new LinkedList<CFGenKbRuleTypeBuff>();
		Iterator<CFGenKbRuleTypeBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbRuleTypeBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRuleType().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() );
			deleteRuleType( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}fcgenkbram;
